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

    public String encrypt(String message) {
        StringBuilder sb = new StringBuilder();
        int len = message.length();

        for (int i = 0; i < len; i++) {
            char c = message.charAt(i);

            int innerIndex = rotors[0].indexOf(c);
            char outerChar1 = rotors[2].charAt(innerIndex);

            int middleIndex = rotors[1].indexOf(outerChar1);
            char finalChar = rotors[2].charAt(middleIndex);

            sb.append(finalChar);
            rotate();
        }

        return sb.toString();
    }


    public String decrypt(String message) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);

            int outerIndex1 = rotors[2].indexOf(c);
            char middleChar = rotors[1].charAt(outerIndex1);

            int outerIndex2 = rotors[2].indexOf(middleChar);
            char finalChar = rotors[0].charAt(outerIndex2);

            sb.append(finalChar);
            rotate();
        }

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
