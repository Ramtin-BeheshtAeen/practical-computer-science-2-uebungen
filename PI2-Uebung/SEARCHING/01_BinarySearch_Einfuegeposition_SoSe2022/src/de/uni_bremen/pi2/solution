package de.uni_bremen.pi2;

/**
 * Aufgabe 3: Implementierung der binären Suche (20 %).
 * Klausur SoSe 2022 (Variante mit Comparable, Einfügeposition bei Misserfolg).
 *
 * Außer dem Comparable dürfen keine Klassen der Laufzeitbibliothek verwendet
 * werden. Wird statt der binären eine lineare Suche implementiert, gibt es
 * zumindest Teilpunkte.
 */
public class BinarySearch
{
    /**
     * Implementiert eine binäre Suche in einem Array. Die Anzahl der Vergleiche
     * zwischen Objekten der Klasse T darf log_2(array.length) + 1 nicht
     * überschreiten.
     * @param array Das Array, in dem gesucht wird. Es ist aufsteigend sortiert
     *              und wird nicht null sein und seine Elemente ebenfalls nicht.
     * @param key Der Wert, nach dem gesucht wird. Wird nicht null sein.
     * @param <T> Der Typ der Elemente.
     * @return Der Index der Fundstelle. Ist der gesuchte Wert nicht enthalten,
     *         wird zurückgegeben, wo er hätte stehen / eingefügt werden müssen.
     *         Damit dies vom erfolgreichen Finden unterschieden werden kann,
     *         wird die Fundstelle negiert und dann noch um 1 erniedrigt.
     *         Hätte der Wert z.B. bei Index 0 stehen müssen, wird -0 - 1 = -1
     *         zurückgegeben, bei Index 4 wäre es -5 (s. Test).
     */
    public static <T extends Comparable<T>> int binarySearch(final T[] array, final T key)
    {
        int right = array.length - 1 ;
        int left  = 0;

        while(left <= right){
            int mid = (left + right) / 2;
            int c   = array[mid].compareTo(key);
            if (c == 0 ){
                return mid;
            }
            else if (c > 0){
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }
        return -left -1;
    }
}
