public class Rotor {

    private String rotorValues;
    private char startChar;

    public Rotor(String v, char c){
        this.rotorValues = new String(v);
        this.startChar = c;

        while(rotorValues.charAt(0) != startChar){
            this.rotate();
        }
    }
    // Rotates the rotor one position clockwise.  The last character in the rotor string moves to the front. Returns true if the rotor has completed a full rotation and the
    public boolean rotate(){
        rotorValues = rotorValues.charAt(rotorValues.length() - 1) + rotorValues.substring(0, rotorValues.length() - 1);
        return rotorValues.charAt(0) == startChar;
    }

    // Returns the index of the specified character within the rotor string.
    public int indexOf(char c){
        return rotorValues.indexOf(c);
    }

    //Returns the character at the specified index 'idx' in the rotor string
    public char charAt(int idx){
        return rotorValues.charAt(idx);
    }
}
