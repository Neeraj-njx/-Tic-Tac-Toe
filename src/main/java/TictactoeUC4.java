public class TictactoeUC4{

    // Method to convert slot number into row and column
    public static int[] getRowCol(int slot) {
        int[] position = new int[2];

        // Convert to zero-based index
        int index = slot - 1;

        // Calculate row and column
        position[0] = index / 3; // row
        position[1] = index % 3; // column

        return position;
    }

    // Test the method
    public static void main(String[] args) {
        int slot = 5; // example input

        int[] pos = getRowCol(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + pos[0]);
        System.out.println("Column: " + pos[1]);
    }
}