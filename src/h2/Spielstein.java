package h2;

public class Spielstein {
	    private int currentRow;
	    private int currentCol;
	    private Spielbrett brett;

	    public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
	        this.currentRow = indexRow;
	        this.currentCol = indexCol;
	        this.brett = brett;
	    }

	    public int getCurrentRow() {
	        return currentRow;
	    }

	    public void setCurrentRow(int currentRow) {
	        this.currentRow = currentRow;
	    }

	    public int getCurrentCol() {
	        return currentCol;
	    }

	    public void setCurrentCol(int currentCol) {
	        this.currentCol = currentCol;
	    }

	    public Spielbrett getBrett() {
	        return brett;
	    }

	    public void setBrett(Spielbrett brett) {
	        this.brett = brett;
	    }

	    // true, wenn die Richtung vom aktuellen Feld aus direkt "raus" führen würde
	    private boolean movesOut() {
	        Feld[][] arr = brett.getBrett();
	        int dim = brett.getDim();

	        Feld f = arr[currentRow][currentCol];
	        if (f == null) {
	            return false; // sollte in Tests i.d.R. nicht passieren
	        }

	        char d = f.getDirection();
	        if (d == 'U') return currentRow == 0;
	        if (d == 'D') return currentRow == dim - 1;
	        if (d == 'L') return currentCol == 0;
	        if (d == 'R') return currentCol == dim - 1;

	        return false; // nur U/D/L/R laut Aufgabenblatt
	    }

	    public void go(int n) {
	        if (n == 0) return;

	        Feld[][] arr = brett.getBrett();
	        int dim = brett.getDim();

	        for (int step = 0; step < n; step++) {
	            Feld current = arr[currentRow][currentCol];
	            if (current == null) {
	                // Falls Brett nicht vollständig befüllt ist: sicherheitshalber stehen bleiben
	                continue;
	            }

	            // boese => bleibt stehen
	            if (current.isBoese()) {
	                continue;
	            }

	            // Wenn Richtung rausführen würde => stehen bleiben
	            if (movesOut()) {
	                continue;
	            }

	            char d = current.getDirection();
	            int nextRow = currentRow;
	            int nextCol = currentCol;

	            if (d == 'U') nextRow--;
	            else if (d == 'D') nextRow++;
	            else if (d == 'L') nextCol--;
	            else if (d == 'R') nextCol++;

	            // Falls Zielfeld nicht existiert => stehen bleiben (zusätzliche Absicherung)
	            if (nextRow < 0 || nextRow >= dim || nextCol < 0 || nextCol >= dim) {
	                continue;
	            }

	            currentRow = nextRow;
	            currentCol = nextCol;
	        }
	    }
	
}
