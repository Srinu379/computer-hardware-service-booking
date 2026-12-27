package hardware.service.booking.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class DemoPasswords {
    private static final int ITERATIONS=210000;
    private DemoPasswords(){}
    public static String encode(String password) {
        byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt);
        return "pbkdf2$"+ITERATIONS+"$"+Base64.getEncoder().encodeToString(salt)+"$"+
            Base64.getEncoder().encodeToString(derive(password,salt,ITERATIONS));
    }
    public static boolean matches(String password,String hash){
        if(password==null||hash==null||password.length()>256)return false;
        try{
            String[] fields=hash.split("\\$");
            if(fields.length!=4 || !fields[0].equals("pbkdf2"))return false;
            int rounds=Integer.parseInt(fields[1]); if(rounds!=ITERATIONS)return false;
            byte[] salt=Base64.getDecoder().decode(fields[2]);
            byte[] expected=Base64.getDecoder().decode(fields[3]);
            return MessageDigest.isEqual(derive(password,salt,rounds),expected);
        } catch(RuntimeException e){return false;}
    }
    private static byte[] derive(String password,byte[] salt,int rounds){
        PBEKeySpec spec=new PBEKeySpec(password.toCharArray(),salt,rounds,256);
        try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}
        catch(Exception e){throw new IllegalStateException("Password hashing failed",e);}
        finally{spec.clearPassword();}
    }
}
