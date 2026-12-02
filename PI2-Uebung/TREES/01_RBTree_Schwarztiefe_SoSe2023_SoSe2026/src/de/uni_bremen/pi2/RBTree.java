package de.uni_bremen.pi2;

/**
 * Aufgabe 5: Schwarztiefe der Blätter eines Rot-Schwarz-Baums (20 %).
 * Klausur SoSe 2023 (Aufgabe 5) und SoSe 2026 (Aufgabe 4, deine Klausur: 1/20).
 *
 * Es dürfen keine Methoden der Laufzeitbibliothek verwendet werden.
 */
public class RBTree
{
    /**
     * Berechnet die Schwarztiefe aller Blätter und überprüft dabei,
     * ob sie tatsächlich immer gleich ist.
     *
     * (Zählweise laut Musterlösung SoSe 2023: gezählt werden die schwarzen
     * Knoten auf dem Weg von der Wurzel zu einem Blatt, die Wurzel selbst
     * eingeschlossen; das Blatt null zählt 0.)
     *
     * @param root Die Wurzel des Rot-Schwarz-Baums. Kann null sein
     *             (also ein Blatt).
     * @return Die Schwarztiefe aller Blätter oder -1, wenn sie nicht
     *         überall gleich ist.
     */
    public static int blackDepthOfLeafs(final RBNode root)
    {
        // TODO: Aufgabe 5 (Musterlösung: 6 Zeilen)
//        return -2; // Platzhalter, damit vor deiner Lösung kein Test zufällig grün ist

            if (root == null) {
                return 0;                      // a leaf (null) counts 0
            }

            final int left = blackDepthOfLeafs(root.getLeft());
            final int right = blackDepthOfLeafs(root.getRight());

            if (left == -1 || left != right) {
                return -1;                     // error below, or the two sides differ
            }

            if (root.isBlack()) {
                return left + 1;               // the node ITSELF counts if it's black
            } else {
                return left;                   // red nodes don't count
            }
    }
}
