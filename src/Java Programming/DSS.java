import java.security.*;
import java.util.Base64;
public class DSS {
public static void main(String[] args) throws Exception {
KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
keyPairGenerator.initialize(2048);
KeyPair keyPair = keyPairGenerator.generateKeyPair();
PublicKey publicKey = keyPair.getPublic();
PrivateKey privateKey = keyPair.getPrivate();
String message = "This is a secret message to be signed.";
byte[] signature = sign(message, privateKey);
boolean isVerified = verify(message, signature, publicKey);
System.out.println();
System.out.println("Original Message: " + message);
System.out.println();
System.out.println("Digital Signature: " + Base64.getEncoder().encodeToString(signature));
System.out.println();
System.out.println("Is Verified: " + isVerified);
System.out.println();
}
public static byte[] sign(String message, PrivateKey privateKey) throws Exception {
Signature signature = Signature.getInstance("SHA256withRSA");
signature.initSign(privateKey);
signature.update(message.getBytes());
return signature.sign();
}
public static boolean verify(String message, byte[] signature, PublicKey publicKey) throws
Exception {
Signature verifier = Signature.getInstance("SHA256withRSA");
verifier.initVerify(publicKey);
verifier.update(message.getBytes());
return verifier.verify(signature);
}
}