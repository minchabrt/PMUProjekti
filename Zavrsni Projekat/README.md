# Liska

Android aplikacija za vođenje kataloga prodavnice sobnih biljaka. Podaci se čuvaju na uređaju u Room bazi `liska.db`.

## Pokretanje

U Android Studiju otvori folder `Zavrsni Projekat`, sačekaj Gradle Sync i pokreni modul `app`. Projekat koristi Android SDK 37 i radi od API 26. Gradle Wrapper je uključen.

## Korišćenje

- Na prvom pokretanju prikazuje se šest primera. Pretraga filtrira nazive bez razlikovanja velikih i malih slova.
- Dugme **Dodaj biljku** otvara prazan obrazac. Kartice prikazuju samo sliku i naziv. Dodir na karticu otvara detalje, a dugme **Izmeni biljku** vodi na obrazac.
- Unesi naziv, grupu, visinu u centimetrima, cenu u celim dinarima i količinu. Visina i cena moraju biti pozitivne. Količina nula označava rasprodat artikal. Opis je opcioni.
- Sačuvaj izmene ili se vrati strelicom bez čuvanja. Za brisanje otvori obrazac za izmenu, izaberi **Obriši biljku** i potvrdi. Brisanje svih stavki ostavlja prazan katalog.

## Organizacija

| Paket | Odgovornost |
| --- | --- |
| `data` | Entitet Plant, SQL upiti u PlantDao, ShopDatabase i PlantRepository |
| `catalog` | CatalogFragment, CatalogViewModel i prikaz liste pomoću PlantAdapter |
| `details` | DetailsFragment i DetailsViewModel prikazuju izabranu biljku iz baze |
| `editor` | EditorFragment, EditorViewModel i validacija u PlantForm |
| `ui` | ShopViewModelFactory kreira modele sa repozitorijumom i ID-jem artikla |

Navigacioni graf u `app/src/main/res/navigation/shop.xml` sadrži tri fragmenta. Safe Args prenosi `plantId` tipa Long. Vrednost 0 označava novi artikal. Za izmenu se učitava red sa prosleđenim ID-jem. Room obaveštava katalog o promenama kroz LiveData. XML obrasca dvosmerno vezuje polja za ViewModel, a upisi koriste korutine u viewModelScope.

Šema prve verzije baze nalazi se u `app/schemas`. Pri budućoj promeni strukture treba povećati verziju i dodati migraciju koja čuva postojeće artikle.

## Provera u PowerShell-u

Iz korena projekta pokreni sledeće komande. Za poslednju je potreban povezan emulator ili uređaj.

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug
.\gradlew.bat connectedDebugAndroidTest
```

PlantFormTest proverava validaciju i formatiranje. DatabaseTest koristi sopstvenu privremenu bazu i proverava podatke posle ponovnog otvaranja. ShopTest prolazi kroz unos, ponovno kreiranje aktivnosti, pretragu, izmenu i brisanje probne biljke.
