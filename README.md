```
┌──────────────────────────────────────┐
│             Restaurant               │
├──────────────────────────────────────┤
│─ name: String = "UNKN"               │
│─ sitzplaetze: int = 0                │
│─ vegetarisch: boolean = false        │
├──────────────────────────────────────┤
│+ Restaurant(neuName, neuSitzplaetze, │
│  neuVegetarisch)                     │
│+ get/set Methoden                    │
│+ printRestaurant()                   │
└──────────────────────────────────────┘
```
Constructor:  
Erstellen Sie ein neues GitHub-Repository nachname_restaurant.  
Erzeugen Sie die leere Klasse und pushen Sie das Projekt.  
Erzeugen Sie die Get-Methoden und pushen Sie das Projekt.  
Erzeugen Sie die Set-Methoden und pushen Sie das Projekt.  
Erzeugen Sie den Konstruktor und pushen Sie das Projekt.  
Prufen Sie das Repository auf github.com.  

Print:  
Roma Restaurant: 80 Sitzplaetze - true  
Akropolis Restaurant: 60 Sitzplaetze - true  
Steakhouse Restaurant: 100 Sitzplaetze - false  

```
┌───────────────────────────────────────────────────────────────────────────────────────────────────────┐
│                                               Restaurant                                              │
├───────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ - name: String = "UNKN"                                                                               │
│ - vegetarisch: boolean = false                                                                        │
│ - lieferdienst: boolean = false                                                                       │
│ - sitzplaetze: int = 1                                                                                │
│ - tische: int = 15                                                                                    │
├───────────────────────────────────────────────────────────────────────────────────────────────────────┤
│ + Restaurant(neuName, neuVegetarisch, neuLieferdienst, neuSitzplaetze, neuTische)                     │
│ + Restaurant(neuName, neuVegetarisch, neuSitzplaetze)                                                 │
│ + Restaurant(neuName, neuVegetarisch)                                                                 │
│ + Restaurant(neuName, neuLieferdienst, neuSitzplaetze)                                                │
│ + Restaurant(neuName, neuSitzplaetze, neuLieferdienst)                                                │
│ + Restaurant(neuName)                                                                                 │
│ + Restaurant()                                                                                        │
│ + get/set Methoden                                                                                    │
│ + printRestaurant()                                                                                   │
└───────────────────────────────────────────────────────────────────────────────────────────────────────┘
```

MuiltipleConstructor:  
Fügen Sie die fehlenden Eigenschaften hinzu (inkl. get/set und Aufruf im Konstruktor).  
Fügen Sie die oben angeführten Konstruktoren hinzu. Welche Konstruktoren können nicht implementiert werden, 
da sie die gleiche Signatur aufweisen wie ein anderer Konstruktor?  

```
┌────────────────────────────────────────────────┐
│                   Restaurant                   │
├────────────────────────────────────────────────┤
│─ name: String = "UNKN"                         │
│─ sitzplaetze: int = 0                          │
│─ vegetarisch: boolean = false                  │
├────────────────────────────────────────────────┤
│+ Restaurant()                                  │
│+ Restaurant(name, sitzplaetze)                 │
│+ Restaurant(name, sitzplaetze, vegetarisch)    │
│+ getName()                                     │
│+ getSitzplaetze()                              │
│+ getVegetarisch()                              │
│+ setName(name)                                 │
│+ setSitzplaetze(sitzplaetze)                   │
│+ setVegetarisch(vegetarisch)                   │
└────────────────────────────────────────────────┘
```

this:  
Ändern Sie die Parameter der set-Methoden und der Konstruktoren.  
Der Parametername soll von neuEigenschaft (Beispiel: neuName) auf eigenschaft (Beispiel: name) geändert werden.  
In den set-Methoden verwenden Sie den this Operator!  

ifPrint:  
Restaurant: VeggieHouse - 80 Sitzplätze - vegetarisch  
Restaurant: SteakHouse - 120 Sitzplätze - nicht vegetarisch      

JavaDoc_SubString:  
Die Eigenschaft name beinhaltet zwei Informationen, getrennt durch ein Leerzeichen.  

Beispiele: - Wien Steirereck - Graz Landhauskeller - Linz Promenadenhof  
Die Methode getStadt() liefert den Teil der Eigenschaft name vor dem ersten Leerzeichen.  
Die Methode getRestaurantname() liefert den Teil der Eigenschaft name nach dem ersten Leerzeichen.  
Sollte kein Leerzeichen vorkommen, wird eine entsprechende Fehlermeldung ausgegeben.  
Testen Sie beide Methoden einschließlich des Fehlerfalls mit einem JUnit-Test.  

```
┌────────────────────────────────────────────────┐
│                   Restaurant                   │
├────────────────────────────────────────────────┤
│─ name: String = "UNKN"                         │
│─ sitzplaetze: int = 1                          │
│─ vegetarisch: boolean = false                  │
├────────────────────────────────────────────────┤
│+ Restaurant(neuName, neuSitzplaetze,           │
│neuVegetarisch)                                 │
│+ get/set Methoden                              │
│+ getStadt(): String                            │
│+ getRestaurantname(): String                   │
└────────────────────────────────────────────────┘
```

if-Methode:  
Die Eigenschaft sitzplaetze muss zwischen 1 und 1000 liegen.  
Im Fehlerfall geben Sie eine entsprechende Fehlermeldung aus.  
Setzen Sie die Eigenschaft auf den Defaultwert!

JUnit:  
Die Eigenschaft sitzplaetze muss zwischen 1 und 1000 liegen.  
Prüfen Sie im JUnit Test ALLE Fälle!  

```
┌──────────────────────────────────────────┐
│               Restaurant                 │
├──────────────────────────────────────────┤
│ - name: String = "UNKN"                  │
│ - sitzplaetze: int = 1                   │
│ - vegetarisch: boolean = false           │
├──────────────────────────────────────────┤
│ + Restaurant(neuName, neuSitzplaetze,    │
│   neuVegetarisch)                        │
│ + get/set Methoden                       │
└──────────────────────────────────────────┘
```

Objektreferenzen:  
Gegeben ist die Klasse Restaurant mit den Eigenschaften name (String), sitzplaetze (int) und vegetarisch (boolean). Bei jedem new-Aufruf werden alle drei Werte in dieser Reihenfolge übergeben.  
Gehen Sie die Methode testen() am Papier Zeile für Zeile durch. Tragen Sie für jede Variable die Eigenschaftswerte des Objekts ein, auf das sie am Ende der Methode verweist.  
  
Variable name, sitzplaetze, vegetarisch  
a  
b          
c          
d          
e  

ifFehler:  
```
┌────────────────────────────────────────┐
│              Restaurant                │
├────────────────────────────────────────┤
│─ name: String = "UNKN"                 │
│─ sitzplaetze: int = 1                  │
│─ vegetarisch: boolean = false          │
├────────────────────────────────────────┤
│+ Restaurant(neuName, neuSitzplaetze,   │
│  neuVegetarisch)                       │
│+ get/set Methoden                      │
└────────────────────────────────────────┘
```
Die Eigenschaft sitzplaetze muss folgende Bedingungen erfüllen:  
  
Wenn vegetarisch == true, muss sitzplaetze zwischen 1 und 200 liegen.  
Wenn vegetarisch == false, muss sitzplaetze zwischen 10 und 1000 liegen.  
  
Im Fehlerfall muss eine entsprechende Fehlermeldung ausgegeben und der nächstgültige Wert zugewiesen werden.  
  
Erstellen Sie einen JUnit-Test, der alle Testfälle überprüft.  
  
Association:
Erstellen Sie zu Ihrer bestehenden Klasse Restaurant die Klasse Restaurantfuehrer gemäß dem UML-Diagramm. Erstellen Sie anschließend die JUnit-Testklasse RestaurantfuehrerTest.  
```
┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓      ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
┃           Restaurantfuehrer            ┃ 0..3 ┃               Restaurant               ┃
┣━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┫━━━━━━┣━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┫
┃ - name: String                         ┃      ┃ - name: String = "UNKN"                ┃
┃ - restaurant0: Restaurant              ┃      ┃ - sitzplaetze: int = 1                 ┃
┃ - restaurant1: Restaurant              ┃      ┃ - vegetarisch: boolean = false         ┃
┃ - restaurant2: Restaurant              ┃      ┣━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┫
┣━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┫      ┃ + Restaurant(neuName: String,          ┃
┃ + Restaurantfuehrer()                  ┃      ┃     neuSitzplaetze: int,               ┃
┃ + Restaurantfuehrer(name: String)      ┃      ┃     neuVegetarisch: boolean)           ┃
┃ + getName(): String                    ┃      ┃ + get-/set-Methoden                    ┃
┃ + setName(name: String): void          ┃      ┃ + printRestaurant(): void              ┃
┃ + hinzufugen(neu: Restaurant): void    ┃      ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
┃ + printRestaurantfuehrer(): void       ┃
┃ + anzRestaurant(): int                 ┃
┃ + anzVegetarisch(): int                ┃
┃ + minSitzplaetze(): int                ┃
┃ + maxSitzplaetze(): int                ┃
┃ + maxSitzplaetzeOhneVegetarisch(): int ┃
┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛
```
Klasse Restaurantfuehrer  
  
    Speichern Sie die Restaurant-Objekte in den drei Attributen restaurant0, restaurant1 und restaurant2. Zu Beginn sind alle drei Plätze leer (null).  
    Der parameterlose Konstruktor setzt den Namen auf "SuperRestaurantfuehrer". Der zweite Konstruktor übernimmt den übergebenen Namen. Implementieren Sie auch getName() und setName().  
    hinzufugen(neu) speichert das übergebene Objekt am ersten freien Platz. Sind alle drei Plätze belegt, geben Sie eine Fehlermeldung aus und behalten Sie die bereits gespeicherten Objekte.  
    printRestaurantfuehrer() gibt zuerst den Namen aus. Rufen Sie anschließend für jedes gespeicherte Objekt printRestaurant() auf.  
    anzRestaurant() liefert die Anzahl der gespeicherten Objekte.  
    anzVegetarisch() zählt die gespeicherten Objekte mit vegetarisch == true.  
    minSitzplaetze() liefert den kleinsten Wert von sitzplaetze unter allen gespeicherten Objekten. Ist kein Objekt gespeichert, liefert die Methode 999999.  
    maxSitzplaetze() liefert den größten Wert von sitzplaetze unter allen gespeicherten Objekten. Ist kein Objekt gespeichert, liefert die Methode -9999.  
    maxSitzplaetzeOhneVegetarisch() liefert den größten Wert von sitzplaetze unter den gespeicherten Objekten mit vegetarisch == false. Gibt es kein passendes Objekt, liefert die Methode -9999.  
  
JUnit-Testklasse RestaurantfuehrerTest  
  
Erzeugen Sie die Testobjekte mit dem Konstruktor, der alle drei Eigenschaften übernimmt (name, sitzplaetze, vegetarisch). Verwenden Sie für sitzplaetze Werte aus dem gültigen Bereich von 1 bis 1000. Prüfen Sie die Rückgabewerte mit assertEquals().  
  
    anzRestaurant() – Prüfen Sie die Anzahl beim leeren Bestand und nach jedem Hinzufügen bis zum dritten Objekt. Versuchen Sie anschließend, ein viertes Objekt hinzuzufügen, und prüfen Sie, dass die Anzahl 3 bleibt.  
    anzVegetarisch() – Prüfen Sie den leeren Bestand sowie Belegungen mit 0, 1, 2 und 3 Objekten, für die vegetarisch == true gilt.  
    minSitzplaetze() und maxSitzplaetze() – Prüfen Sie für beide Methoden den leeren Bestand. Wählen Sie die Reihenfolge der Objekte so, dass der gesuchte Wert in jeweils einem Test am ersten, zweiten oder dritten Platz steht.  
    maxSitzplaetzeOhneVegetarisch() – Prüfen Sie den leeren Bestand, eine Belegung mit ausschließlich vegetarisch == true und eine gemischte Belegung. Wählen Sie im gemischten Fall die Werte so, dass das Objekt mit dem größten Wert von sitzplaetze
    insgesamt die Eigenschaft vegetarisch == true hat.  