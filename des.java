import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import java.util.Base64;
import java.util.Scanner;

public class DESExample{

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        // Input message
        System.out.print("Enter message: ");
        String message = sc.nextLine();

        // Input key (must be 8 bytes for DES)
        System.out.print("Enter 8-character key: ");
        String keyStr = sc.nextLine();

        byte[] keyBytes = keyStr.getBytes();

        DESKeySpec desKeySpec = new DESKeySpec(keyBytes);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey secretKey = keyFactory.generateSecret(desKeySpec);

        // Encryption
        Cipher encryptCipher = Cipher.getInstance("DES");
        encryptCipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = encryptCipher.doFinal(message.getBytes());

        String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);

        // Decryption
        Cipher decryptCipher = Cipher.getInstance("DES");
        decryptCipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = decryptCipher.doFinal(Base64.getDecoder().decode(encryptedText));

        String decryptedText = new String(decryptedBytes);

        // Output
        System.out.println("Original Message : " + message);
        System.out.println("Encrypted Message: " + encryptedText);
        System.out.println("Decrypted Message: " + decryptedText);
        sc.close();
    }
}