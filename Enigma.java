public class Enigma {

    private String rotorInit[] = {"#GNUAHOVBIPWCJQXDKRYELSZFMT",
            "#EJOTYCHMRWAFKPUZDINSXBGLQV",
            "#BDFHJLNPRTVXZACEGIKMOQSUWY",
            "#NWDKHGXZVRIFJBLMAOPSCYUTQE",
            "#TGOWHLIFMCSZYRVXQABUPEJKND"};

    private Rotor[] rotors;

    public Enigma(int id1, int id2, int id3, String start){
        rotors = new Rotor[3];
        rotors[0] = new Rotor(rotorInit[id1-1], start.charAt(0));
        rotors[1] = new Rotor(rotorInit[id2-1], start.charAt(1));
        rotors[2] = new Rotor(rotorInit[id3-1], start.charAt(2));
    }

    // Encrypts a given message by passing each character through
    public String encrypt(String message) {
        StringBuilder sb = new StringBuilder();
        int len = message.length();

        // Loop through every character in the input message
        for (int i = 0; i < len; i++) {
            char c = message.charAt(i);
        // Find the position of the character in the first rotor
            int innerIndex = rotors[0].indexOf(c);
        // Substitute using rotor 3 with that index
            char outerChar1 = rotors[2].charAt(innerIndex);
        // Find the index of that substituted char in rotor 2
            int middleIndex = rotors[1].indexOf(outerChar1);
        // Substitute again using rotor 3
            char finalChar = rotors[2].charAt(middleIndex);
        // Append the final encrypted character
            sb.append(finalChar);
            rotate();
        }
        // Return the encrypted message
        return sb.toString();
    }


    public String decrypt(String message) {
        StringBuilder sb = new StringBuilder();
        // Loop through every encrypted character
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);

        // Find position of the encrypted char in rotor 3
            int outerIndex1 = rotors[2].indexOf(c);
        // Substitute using rotor 2
            char middleChar = rotors[1].charAt(outerIndex1);
        // Find the position of that char in rotor 3
            int outerIndex2 = rotors[2].indexOf(middleChar);
        // Substitute back to original using rotor 1
            char finalChar = rotors[0].charAt(outerIndex2);
            
        // Append the decrypted character
            sb.append(finalChar);
            rotate();
        }
        // Return the decrypted message
        return sb.toString();
    }

    private void rotate(){
        if(rotors[0].rotate()){
            if(rotors[1].rotate()){
                rotors[2].rotate();
            }
        }
    }
}
