package encript;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Cripting {

    private static Cripting instance;
    private static MessageDigest md;

    public Cripting() {

    }
/*
  The digested[i] & 0xff ensures that only the 8 least significant bits of digested[i] can be non-zero .
    0xff is 255 in decimal base and 00000000 00000000 00000000 11111111 in binary base When you make the bitwise
    operation AND (&) with any byte it will ensure that only the least important bits in the resulting number can be non zero. 
    Example: 00000000 00000000 00000000 11111111 (255) & 00000000 00011111 00000000 01000000 (8000) => 00000000 00000000 00000000 01000000
*/  
    public String encrypt(String password) {
        try {
            md = MessageDigest.getInstance("MD5");
            md.update(password.getBytes());
            byte[] digested = md.digest();
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < digested.length; i++) {
                if ((0xff & digested[i]) < 0x10) {
                    sb.append("0" + Integer.toHexString((0xff & digested[i])));
                } else {
                    sb.append(Integer.toHexString(0xff & digested[i]));
                }
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException ex) {
            Logger.getLogger(Cripting.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public static Cripting getInstance(){
        if(instance==null){
            instance = new Cripting();
        }
        return instance;
    }
    
}
