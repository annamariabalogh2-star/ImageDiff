# ImageDiff (mátrix/„kép” összehasonlító program)
Ez egy egyszerű **Java Maven** projekt, amely két R × C méretű mátrixot (képet) hasonlít össze.  
A program megkeresi a legkisebb téglalapot, ahol a két kép különbözik egymástól.

## Mit tud a program?
1. Beolvassa két mátrix adatait egy `input.txt` fájlból.
    - Az első sorban: `R C` (sorok és oszlopok száma).
    - Következő R sor: az első mátrix.
    - Következő R sor: a második mátrix.
2. Megvizsgálja, hogy a két mátrix azonos-e.
    - Ha igen, akkor a kimenet:
      ```
      -1 -1 -1 -1
      ```  
3. Ha eltérnek, meghatározza a legkisebb téglalapot, amely lefedi az eltéréseket.
4. Kiírja a téglalap bal felső és jobb alsó sarkának koordinátáit (x1, y1, x2, y2), **1-alapú indexeléssel**.

## Példa bemenet (`input.txt`)
3 3
1 2 3
4 5 6
7 8 9
1 2 3
4 0 6
7 8 9


## Példa kimenet
2 2 2 2


(Második sor, második oszlop különbözik → a különbség téglalap csak az a cella.)

## Technológia
- Java 21
- Maven  
