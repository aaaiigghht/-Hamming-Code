public class CodeWars {

    public String encode(String text) {
        StringBuilder bits = new StringBuilder();
        for (char c : text.toCharArray()) {
            String binary = String.format("%8s",
                Integer.toBinaryString(c)).replace(' ', '0');
            for (char bit : binary.toCharArray()) {
                bits.append(bit).append(bit).append(bit);
            }
        }
        return bits.toString();
    }

    public String decode(String bits) {
        StringBuilder binary = new StringBuilder();
        StringBuilder text = new StringBuilder();

        for (int i = 0; i < bits.length(); i += 3) {
            int ones = 0;
            for (int j = 0; j < 3; j++) {
                if (bits.charAt(i + j) == '1') {
                    ones++;
                }
            }

            binary.append(ones >= 2 ? '1' : '0');
        }
        for (int i = 0; i < binary.length(); i += 8) {
            String byteValue = binary.substring(i, i + 8);
            text.append((char) Integer.parseInt(byteValue, 2));
        }

        return text.toString();
    }
}
