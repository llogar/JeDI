# JeDI – open source Slovenian eOI javacard implementation

JeDI je odprtokodni Java Card aplet, ki simulira elektronski del slovenske osebne izkaznice (eOI). Namenjen je razvoju in testiranju programske opreme, ki dela z eOI, na primer [OpenSC](https://github.com/OpenSC/OpenSC), brez uporabe prave osebne izkaznice.

*JeDI is an open source Java Card applet that simulates the electronic part of the Slovenian national ID card (eOI). It is meant for developing and testing eOI software without a real card. All keys, certificates and PIN/PUK/CAN values in this repository are made up.*

## Pomembno opozorilo

- **Vsi osebni podatki, ključi, certifikati ter vrednosti PIN, PUK in CAN so izmišljeni.** Imetnik »Fran Novak« ni resnična oseba.
- Vgrajeni certifikati CA nosijo enaka imena kot pravi certifikati SI-TRUST, da je simulacija zvesta, vendar so **ustvarjeni za ta projekt z drugimi ključi**. Z njimi izdani certifikati se ne preverijo proti pravim SI-TRUST CA.
- **Vgrajenih korenskih certifikatov ne dodajajte med zaupanja vredne**, razen v izoliranem testnem okolju.
- Zasebni ključi so javno objavljeni. Podpisi, narejeni s to kartico, nimajo nobene pravne veljave in ničesar ne dokazujejo.
- Aplet ni osebni dokument in ni namenjen predstavljanju za drugo osebo ali produkcijski rabi.
- Projekt ni povezan z Republiko Slovenijo, SI-TRUST ali proizvajalcem kartice in ga ti niso potrdili.

## Kaj podpira

- PACE (ECDH-GM, AES-256, BrainpoolP256r1) in varno sporočanje (secure messaging)
- podpisovanje ECDSA s ključi P-384
- preverjanje, menjavo in odblokiranje PIN s kodo PUK
- datotečno strukturo PKCS#15 s certifikati
- kontaktni in brezkontaktni vmesnik

Paket `E828BD080F` vsebuje en aplet, ki se namesti trikrat:

| AID instance | Ime | Ključi |
|---|---|---|
| `E828BD080F014E585030` | Podpis in prijava | prijava (visoka raven) z Norm PIN, podpis s Sig PIN |
| `E828BD080F014E585031` | Prijava brez PIN-a | prijava (nizka raven) brez PIN |
| `A0000002471001` | eMRTD | EF.CardAccess, PACE ter DG1 (MRZ) in DG11 (ime imetnika) |

Norm PIN in PUK sta skupna vsem trem instancam. Sig PIN je treba vnesti pred vsakim podpisom.

## Prevajanje

Potrebujete JDK 11, Apache Ant, Git, Bash in internetno povezavo ob prvem prevajanju.

```sh
ant cap
```

Ant v mapo `tools/` sam prenese [ant-javacard](https://github.com/martinpaljak/ant-javacard) in Java Card SDK 3.0.5u3 iz repozitorija [oracle_javacard_sdks](https://github.com/martinpaljak/oracle_javacard_sdks), prevede aplet in preveri CAP. Rezultat je `build/jedi.cap`. Za SDK veljajo licenčni pogoji podjetja Oracle.

Če orodji že imate, nastavite spremenljivki `JC_HOME` in `ANT_JAVACARD_JAR`.

## Namestitev na kartico

Potrebujete programabilno kartico Java Card 3.0.5 z znanimi ključi GlobalPlatform in podporo za uporabljene algoritme. Ciljne kartice projekta so NXP J3Rxxx (na primer J3R180), ki podpirajo kontaktni in brezkontaktni vmesnik. Za namestitev lahko uporabite [GlobalPlatformPro](https://github.com/martinpaljak/GlobalPlatformPro):

```sh
java -jar gp.jar --load build/jedi.cap

java -jar gp.jar --create E828BD080F014E585030 --privs CardReset \
  --package E828BD080F --applet E828BD080F014E585030 \
  --params C924E10AE828BD080F014E585030E00131313232333331323334353639383736353433323130

java -jar gp.jar --create E828BD080F014E585031 \
  --package E828BD080F --applet E828BD080F014E585030 \
  --params C924E10AE828BD080F014E585031E00131313232333331323334353639383736353433323130

java -jar gp.jar --create A0000002471001 \
  --package E828BD080F --applet E828BD080F014E585030 \
  --params C921E107A0000002471001E00131313232333331323334353639383736353433323130
```

Možnost `--privs CardReset` nastavi prvo instanco kot privzeto izbrano.

Po namestitvi kartico **odstranite iz čitalnika in jo znova vstavite** ali jo ponastavite z `opensc-tool --reset`, sicer ostane izbran upravljalnik kartice.

Zgornji parametri nastavijo testne vrednosti:

| Koda | Vrednost |
|---|---|
| CAN | `112233` |
| Norm PIN in Sig PIN | `123456` |
| PUK | `9876543210` |

Za druge vrednosti zamenjajte zadnjih 22 bajtov parametrov: CAN (6 števk), PIN (6 števk) in PUK (10 števk), zapisane kot ASCII v šestnajstiški obliki. Pri vseh treh instancah uporabite enake vrednosti.

Aplet skupaj z vsemi tremi instancami odstranite z:

```sh
java -jar gp.jar --force --delete E828BD080F
```

## Uporaba z uradnim medprogramjem (IDProtect client, eOsebna)

Uradno medprogramje za eOI, IDProtect client (za Windows) in eOsebna za Android kartico z JeDI prepoznata kot pravo. Le na Windows je oba korenska CA certifikata potrebno namestiti ročno, saj jih klient ne prebere in namesti s kartice ampak originalna verjetno prebere s spleta.

**Ker se lažna potrdila le malo razlikujejo od pravih in jih je zato težko ločiti, odsvetujem uporabo oziroma namestitev na računalniku, ki je namenjen delu.**

## Uporaba z OpenSC

Gonilnik `eoi` v OpenSC prepozna kartico po ATR:

- kontaktno: `3B:D5:18:FF:81:91:FE:1F:C3:80:73:C8:21:10:0A`
- brezkontaktno: `3B:85:80:01:80:73:C8:21:10:0E`

Kartice z drugačnim ATR gonilnik ne bo prepoznal samodejno.

Pri brezkontaktni uporabi gonilniku podajte CAN, na primer `export EOI_CAN=112233`. Pri kontaktni ga prebere s kartice.

```sh
pkcs15-tool --dump
pkcs11-tool --list-token-slots
pkcs11-tool --login --pin 123456 --list-objects
```

Za podpisovanje z OpenSSL potrebujete še pogon (engine) PKCS#11, v Debianu in Ubuntuju je to paket `libengine-pkcs11-openssl` (glej [Wiki](https://github.com/llogar/JeDI/wiki/JeDI-Wiki)):

```sh
sudo apt install libengine-pkcs11-openssl
```

Podpis testnega niza podatkov "12345678":

```sh
echo "12345678" | openssl dgst -sha256 -engine pkcs11 -keyform engine -sign "pkcs11:type=private;token=Podpis%20in%20prijava%20%28Norm%20PIN%29;id=%7b%65%33%61%31%61%61%62%35%2d%32%37%61%62%2d%63%66%38%66%2d%32%37%34%30%2d%37%66%32%39%38%39%65%65%30%36%34%30%7d?pin-value=123456" -out signature.der
```

Preverjanje podpisa:

```sh
pkcs11-tool --read-object --uri "pkcs11:type=public;token=Podpis%20in%20prijava%20%28Norm%20PIN%29;id=%7b%65%33%61%31%61%61%62%35%2d%32%37%61%62%2d%63%66%38%66%2d%32%37%34%30%2d%37%66%32%39%38%39%65%65%30%36%34%30%7d" --output-file pubkey.der
echo "12345678" | openssl dgst -sha256 -verify pubkey.der -signature signature.der
```

## Struktura projekta

- `certs` - mapa vsebuje certifikate, ki so uporabljeni v aplikaciji
- `keys` - ključi za certifikate iz mape 'certs'
- `src/si/llogar/jedi/JeDIApplet.java` – aplet
- `src/si/llogar/jedi/PodpisInPrijava*.java` – testni ključi, certifikati in datoteke PKCS#15 aplikacije »Podpis in prijava«
- `src/si/llogar/jedi/PrijavaBrezPINa*.java` – testni ključ, certifikati in datoteke PKCS#15 aplikacije »Prijava brez PIN-a«
- `src/si/llogar/jedi/CommonFiles.java` – datoteke in oznake datotek (FID), skupne obema aplikacijama
- `src/si/llogar/jedi/CardData.java` – datoteke na ravni kartice (EF.CardAccess, EF.DIR in EF.CAN)
- `src/si/llogar/jedi/eMRTD.java` – podatkovni skupini DG1 in DG11 aplikacije eMRTD
- `src/si/llogar/jedi/PinSharing.java` – vmesnik za skupno rabo Norm PIN in PUK med instancami
- `src/si/llogar/jedi/UserData.java` – privzete vrednosti PIN, PUK in CAN
- `src/si/llogar/jedi/CurveData.java`, `src/si/llogar/jedi/PaceCurveData.java` – parametri krivulj
- `src/si/llogar/jedi/ISO7816ext.java` – dodatne statusne besede ISO 7816
- `tools/verify-cap.sh` – preverjanje datoteke CAP
- `tools/JeDI-vsmartcard.sh` - zažene ali ustavi navidezno kartico in čitalnik
- `tools/JeDI-jcardengine.sh` - enako s simulatorjem jcardengine (`start [T=1|T=CL]`, `stop`, `restart`, `reset`, `connect-secondary`, `edit`)
- `tools/build_JeDI.sh` - enovrstičnica (oneliner), ki ustvari okolje, prevede aplikacijo in zažene nekaj testov (glej [Wiki](https://github.com/llogar/JeDI/wiki/JeDI-Wiki))
- `tools/install-params.sh` - ustvari hex zapis, ki vsebuje CAN, PIN in PUK
- `build.xml` – prevajanje z Ant

## Licenca

Copyright (C) 2026 Luka Logar

JeDI je prosto programje. Razširjate in spreminjate ga lahko pod pogoji licence GNU General Public License, kot jo je objavila Free Software Foundation, različice 3 ali (po vaši izbiri) katerekoli poznejše različice. Program je na voljo **brez kakršnegakoli jamstva**. Celotno besedilo je v datoteki [LICENSE](LICENSE).

Orodji, ki ju prenese Ant (ant-javacard in Oracle Java Card SDK), nista del tega repozitorija in imata svoji licenci.
