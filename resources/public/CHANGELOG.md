## 1.0.13 - 1.0.15 (2025-04-25)

- Technical fix in mail
- upgrade to new GEARS version

## 1.0.12 (2024-12-17)

### technisch (1 change)

- Van incrementele naar volledige hergeneratie. Dit omdat de vorige versie van GEARS een incrementele generatie niet toestaat. 

## 1.0.11 (2024-12-17)

### functioneel (1 change)

- [#123 Gebruiker kan kiezen om actieve leden of alle leden te exporteren](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/1707acf7e58deebe448df3d27f31f9ca6d162130) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/11)) 

## 1.0.10 (2024-11-16)

### functioneel (4 changes)

- [#120: evenement_coordinator kan deelnemers selecteren voor evenement](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/43fec6c0153923d4f076d99e7cf6d6cc6e4f7d58) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/10))
- [#119: Evenement bedrag kan nu ook een "bedrag per deelnemer" zijn. ](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/2461418bbacd9f02630d788ab0b44b1ab26aabdb) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/9))
- [#118: Gebruiker en dus ook email aanpassen vanuit Lid details](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/b788fb979f944405a7829977b1ade1f69d66c859) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/8))
- [#117 vertaal update parameters naar nederlands](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/d94399526c08a03d920ceaec502c278b9137e867) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/7)) 

## 1.0.9 (2024-09-16)

### functioneel (1 change)

- [afvang email uitzetten met lege waarde (`overrideToAddress: null`)](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/84ca6a9314964efb8d17518df106a2a9e8d8328e)

## 1.0.8 (2024-09-11)

### functioneel (1 change)

- [#116 ovv nu enkel met lidnummer en niet ook met naam van lid/donateur](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/0cac4ebdad2af8374cf8e38be62395f58ac1c2a7) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/6)) 

## 1.0.7 (2024-09-06)

### functioneel (1 change)

- [#115 verbetering op `t.a.v. enkel tonen als bedrijfsnaam leeg is`](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/9cb9fef9544207cef52f65819339ce8552151fcb) 

## 1.0.6 (2024-09-06)

### funcitoneel (7 changes)

- [#114 losse factuur template](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/4dc2c5a1bb97d350fd4e9dcb9688a27bf01343ec) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/5))
- [#103 in factuur staat nu `t.a.v.` voor persoon bij bedrijfsnaam](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/eca00178e7f0d7958e5d56ae158fe4c05977d2e0) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/4))
- [#110 uitschrijven met datum en bevestigingmails](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/1d0b64dd6524d4401f102961898e5295d3c49853)
- [facturen toegevoegd aan view `mijn leden` en aangemelde evenemente en facturen...](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/a3ac80fb9e9f45d5f46595206bd57d7fcba4f0f8) ([merge request](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/merge_requests/3))
- [facturatie email configureerbaar](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/39cbc5dde5a93ee17ab98b8f258f263ebfc37230)
- [vooringevuld 1ste abonnement bij **lid aanmelden**](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/1622d2502e9e9efad554cfbd82b16266acf1fb51)
- [Abonnement(en) incl. historie toegevoegd aan lid views](https://gitlab.xlrit.com/xlrit/clients/pluumke/ledenadministratie_specs/-/commit/2ed0f5d6cc0e188f36785ec4ac63a285aa4d6a57) 

## 1.0.4 en 1.0.5

Enkel technische wijzigingen (upgrade naar Java versie 21 en een fix waardoor overrideToAddress weer werkt)

## 1.0.3

**Functioneel:**

- **#022** Evenement functionaliteit (bijv. voor competities) nu afgerond. Zie handleiding.
- **#082** In Verwerk betalingen kun je nu ook factuurinformatie zien.
- **#083** Facturen hebben nu ook factuurregels waar de echte facturatie info in staat
- **#084** Een willekeurige losse factuur kunnen maken en mailen.
- **#085** Datum en vervaldatum van factuur nu ook zichtbaar in lijsten en details
- **#087** Abonnementen (als generieke vervanging van lidmaatschap en de kosten die hierbij gemoeid zijn)
- **#088** Extra proces "Nieuw lid" voor ledenbeheerder. Let op: speciaal bedoeld voor gebruik als algemene ledenadministratie. Dus niet voor een badminton ledenadministratie. 
- **#089** Meest recente facturen als eerste in facturenlijsten.
- **#090** Leden hebben nu ook een lidnummer.
- **#091** Diverse verbeteringen voor vereniging Prattenburg:
  - Geen gebruik van term "Contributie" in de  factuur
  - Lidnummers worden automatisch toegewezen als een nieuw lid wordt aangemaakt en zitten nu ook in factuur. 
  - ovv wordt dan ook de werkelijke lidnummer en achternaam
  - Omschrijving eindigd met "... voor Ronald Knigge". Dat deel zou weggelaten kunnen worden: t.b.v. generieke herbruikbaarheid is dit deel zo gelaten. 
  - Prattenburg styling en logo toegevoegd.
  - De 0 facturen bij start v factureren ook niet meenemen in samenvatting.
  - Aangepaste contributie ook voor jaarbetalers.
  - Aanhef erbij. Gewoon tekstveld. Komt voor de naam van de persoon op factuur. 
  - Bedrijfsnaam erbij. En die komt in de factuur boven de naam van de persoon.
  - Aangemeld per. Is vrij datum veld.
  - Fix error `Found shared references to a collection` in proces 'Abonnement wijzigen'

**Overig:**

- verval_datum is nu datum + 1 maand (i.p.v. current_date() + 1 maand)
- COMPETITIES hernoemd naar EVENEMENTEN
- Rol `penning_meester` hernoemd naar `penningmeester` en `competitie_coordinator` naar `evenement_coordinator`.
- Ledenadministratie generiek herbruikbaar gemaakt. Hierdoor ook makkelijker herbruikbaar voor vereniging Prattenburg.
- Menu geherstructureerd inclusief toevoegingen voor technische applicatiebeheerder (alle taken, alle processen, alle installaties).
- emails en facturatie generieker gemaakt en parametergestuurd waardoor ook andere verenigingen het kunnen gebruiken.

## 1.0.2

**Technisch:**

- fix in deployment commandos
- versienummer in gears.json aangepast. 


## 1.0.2

**Technisch:**

- handleiding.html is niet meegegaan in vorige release. Deze release corrigeert dat.

## 1.0.1

**Functioneel:**

- **#079** handleiding toegevoegd (onder menu Info)
- **#080** nummer, bedrag en omschrijving als eerste in facturenlijsten en details
- **#081** vanuit lid detailscherm de bijhorende facturen kunnen zien.

**Technisch:**

- scherm testen verbetert
- betere voorbereiding voor deployment naar productie
- correcte release nummering in technische instellingen bestand

## 1.0.0

**Functioneel:**

- **#077** factuur nummer toegevoegd aan factuur lijst en detailschermen (incl. test scenarios ter controle van dit nummer).

## 0.9.11 - 0.9.15

**Functioneel:**

- Pluumke styling overgenomen van huidige pluumpke-lent.nl site.

**Technisch:**

- deployment naar productie toegevoegd en fouten hierin opgelost
- Update Liquibase changelog [ci liquibase]
- testgebruikers op inactief gezet (voor de zekerheid)
- Frontend heeft nu een titel met versienummer
- Fix in geautomatiseerde testen a.g.v. versieophoging.

## 0.9.10

**Functioneel:**

- **#070** Interne opmerking per lid bij kunnen houden. 
- **#075** optionele afwijkende contributie toegevoegd om het bijv. mogelijk maken dat sommige leden (trainers, ere-leden) geen of een afwijkende contributie betalen. Let op: enkel mogelijk voor maandbetalers.

**Technisch:**

- hernoem release script naar `release` (.i.p.v. het langere `release_n_deploy`)
- deployment gereed voor `prod` gemaakt.

## 0.9.9

- **#069** export van ledenlijst incl. emails in .csv bestand wat direct te openen is in MS Excel.

## 0.9.8

**Technisch:**

Een puur technische versie als voorbereiding op de go-live.

## 0.9.7

**Functioneel:**

- **#061** standaard verzendadres staat nu op `bestuur@pluumke-lent.nl`. 
- **#062** based on in lid aanmelden passend maken zodat je niet hoeft te scrollen.
- **#063** Te name van van dit IBAN rekeningnummer.
- **#064** Lid op pauze kunnen zetten. Bijv. met 0 factuur.
- **#065** factuur pdf NIET laten zien tijdens verwerken betalingen.
- **#066** `factuurs` in verwerken betalingen.
- **#067** Akkoord van beheerder bij nieuw lid komt nu ook in overzichten van bestuur terug (leden en wachtlijst).
- **#068** factureren in een specifieke periode werkt nu wel door vervangen van `gefactureerd_tot_en_met` met kijken of er nog nog geen factureren zijn terwijl dat wel zo zou moeten zijn.

**Technisch:**

- **#060** er wordt geen mail meer gestuurd vanuit de testomgeving naar adressen die eindgen met `@xlrit.local`.

## 0.9.6

**Functioneel:**

- **#57a** Verwerken eenmalige inschrijfgeld.

**Extra:**

- Contributie geactualiseerd (168 voor jeugd en 240 voor senioren)

## 0.9.5

- **#025** `factureren-tot` kan nu zelf bepaald worden. Hierdoor kun je ook een maand ervoor kiezen, mocht je bijv. een maandje vergeten zijn. 
- **#035** Gebruiker moet nieuw lidmaatschap en bij maandfacturatie ook de automatische incasso akkoorderen. Dit incl. benodigde velden zoals IBAN, te naamstelling en akkoord. 
- **#036** Bestuur moet namens een lid kunnen acteren. Bijv. bij digibeten. Moet nog wel goed getest worden. 
- **#058** enkel factureren als lidmaatschap nog niet beëindigd is.

## 0.9.4

**Functioneel:**

- **#031** Losse wachtlijst view
- **#032** betaald of niet en interne opmerking kunnen van een factuur gewijzigd worden. Zowel per factuur individueel als ook in 1x voor alle openstaande facturen. 
- **#033** Link naar Pluumke standaard email (alleen voor secretaris, penningmeester en competitie_coordinator).
- **#034** Verstuur factuur opnieuw (kan ook vanuit Factuur). **Let op:** je krijgt nu nog geen melding dat het gelukt is als je dit doet vanuit de `facturen` view.
- **#037** Overdragen beheer van lidmaatschap naar nieuwe beheerder. Bijv. kid wordt volwassen, beheerder wordt overgedragen aan dat kind en facturen moeten naar email van dat kind. 
- **#042** Datums in mails en facturen in nederlandse d-M-jjjj formaat.
- **#043** In factuur staat nu `Noelle$voorvoegselin`.
- **#045** In factuur de dubbele puntje achter Factuurnummer precies boven de andere dubbele puntjes eronder.
- **#049** Redundante "selecteer lid" scherm (bijv. bij wijzigen lid vanuit ledenlijst) wordt indien mogelijk overgeslagen.
- **#052** einde_lidmaatschap toegevoegd in alle leden views
- **#053** audit velden (aangemaakt, aangemaakt_door, gewijzigd, gewijzigd_door) in alle interne leden views
- **#054** Wijzigingen en toekomstige wijzigingen beschikbaar via menu **Info**
- **#055** Lid kan ook achteraf op de wachtlijst gezet worden door veld start_lidmaatschap leeg te maken. Let op: dit is enkel bedoeld om een vergissing te corrigeren. 
- **#056** redundante spatie verwijderd uit volledige naam van een lid.

**Technisch:**

- **#028** Test override adres configureren in test. Dit bleek niet meer relevant te zijn omdat we enkel eigen test mail adresssen gebruiken in de test omgeving. 
- **#057** factuur versturing herbruikbaarder en eenvoudiger gemaakt.

## 0.9.3

**Functioneel:**

- **#005** Automatisch gegenereerd wachtwoord wordt naar nieuw geregistreerd persoon gemaild. Uiteraard een mooie mail met uitleg e.d.
- **#050** Status er uit want start en einde lidmaatschap is voldoende. Dit maakt de volgende bevinding niet meer van toepassing:
  - **#011** Het feit dat een lid actief kan zijn of op wachtlijst staat gebruiken. Bijv. enkel actieve leden in lijsten of keuze lijstjes. En een losse wachtlijst. 
- **#017** Underscores (_) verwijderd uit labels lijst en detail weergaves.
- **#019** In `leden.yml` en `mijn gegevens.yml` ook inzichtelijk maken welke competities je hebt ingeschreven. 
- **#020** In `menu.json` Leden onder beschikbare taken zetten (was al in vorige versies opgelost)
- **#021** Link naar Aanmelden competitie vanuit `mijn_leden.yml`
- **#023** Parameters aanpasbaar door secretaris en of penningmeester (was al in vorige versies opgelost)
- **#024** Een normale_gebruiker van meerdere leden (vaak kinderen) kan het beheer van een kind overdragen aan dat kind zelf (als ze volwassen worden bijv.). Het proces heet dan "Overdragen beheer" hierin kun je kiezen wie het beheer over gaat nemen. Dit kan ook naar een binnen dit proces gecreëerde normale_gebruiker.
- **#026** Subject v factuur mail aanpassen aan wat voor soort factuur het is (was al in vorige versies opgelost)
- **#029** Indien gekozen wordt voor Nee bij factureren, gaat ie ook niet factureren (was al in vorige versies opgelost)
- **#030** Vanuit **Leden** moet bestuur ook kunnen wijzigen (nu alleen maar je "eigen" leden) (was al in vorige versies opgelost)
- **#048** Einde lidmaatschap kunnen aanpassen door bestuur. Dit maakt de volgende bevinding niet meer van toepassing omdat je dit al kunt door de Einde lidmaatschap in te vullen:
  - **#047** Vanuit Leden lijst moet je een lid ook kunnen uitschrijven. 

**Technisch:**

- attribuut COMPETITIE.competitie_bedrag is dubbelop, dus heet het nu COMPETITIE.bedrag.
- submit voor nieuwe processen nu met "this" (ipv. "id"). Dit zou submit beter moeten laten werken.

## 0.9.2

**Functioneel:**

- **#039** Om verwarring te voorkomen met enkel beheerder een email adres hebben.
- **#040** je kunt je eigen gebruikersgevens (o.a. email) aanpassen.
- **#041** secretaris kan van alle gebruikers diens gegevens aanpassen. Dit incl. rollen die een gebruikers heeft.


## 0.9.1

**Technisch:**

- fout opgelost in deployment en production en test data script. 
- fout in versie 0.9.0: "facturen werden niet gestuurd". Dit betreft bug in GEARS dat to_file(DOCUMENT) nog niet wacht to publish van DOCUMENT.

## 0.9.0

- **#008** Bij het springen vanuit lijsten en details naar een actie, hoef je de keuze niet nogmaals te bevestigen. Dit geldt nu voor:
    - Nieuw competitie
    - Nieuw lid
    - Uitschrijven lid
- Uitschrijven lid moet onmogelijk zijn vanuit overzicht van Oud leden. 
- `Voorvoegsel` is nu `Tussenvoegsel` (van de, van der, van, etc) en staat tussen voornaam en achternaam op alle schermen. 
- **#009** Secretaris ziet naam van nieuw lid in zijn takenbakje. 
- **#010** Een lid kan op de wachtlijst kan geen start lidmaatschap hebben en vice versa.
- **#013** Bondsnummer kunnen opgeven bij aanmelding. 
- **#014** Bij aanmelden lid kun je bondsnunmer al opgeven. Dit wordt doorgegeven aan secretaris bij verwerken van die aanmelding. 
- **#015** Secretaris kan nu alle gegevens van een lid aan kunnen passen. Dus ook bondsnr. Er kan ook een nieuwe beheerder gekozen worden.
- **#016** Bondsnummer komt nu terug in alle lijst/detail weergaves.
- **#018** Geb_datum hernoemd naar Geboortedatum.

## 0.8.9

**Functioneel:**

- instelbare naam v penningsmeester onder mail en factuur
- factuur als bestand zichtbaar/downloadbaar via menu **Facturen** en **Mijn facturen**
- - **#006** Om overvloedige emails te voorkomen worden maandfacturen nu niet gemaild
- alleen geautoriseerde gebruikers kunnen bij hun toegestane informatie
- **#007** Betere emails voor facturen. Bijv. beter onderwerp en omschrijvingen.
- **#002** beheerders van Leden kunnen een lid niet 2x voor dezelfde competitie opgeven. 
- **#004** Factureren proces interactief maken. Dus bijv. een lijstje laten zien van wie voor wat een factuur gaat krijgen. En dan een Weet u het zeker ja nee veld erbij.  


**Technisch:**

- **#001** Uit testomgeving kunnen niet zomaar mails verstuurd worden
- **#003** Facturen proces hernoemen naar `factureren.sn`


## versies daarvoor

- **Leden:**
  - Nieuwe leden toevoegen
  - Leden kunnen wijzigen
  - Uitschrijven leden
- **Facturatie:**
  - Jaarfacturatie
  - Maandfacturatie
  - Facturatie omtrent competities
- **Competities:**
  - Competitie maken
  - Aanmelden voor competitie
- **Doorzoekbare informatie voor bestuursrollen:**
  - Leden
  - Facturen
  - Competities
  - Gebruikers
- **Doorzoekbare informatie voor leden**
  - Mijn leden
  - Mijn facturen        
