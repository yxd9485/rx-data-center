package com.rxzh.data.utils;

import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import javax.crypto.Cipher;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/11/7 13:18
 */
public class PaymentRSAUtil {

    // 加密算法
    private static final String ALGORITHM = "RSA";

    // 获取密钥对
    public static KeyPair generateKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(ALGORITHM);
        keyPairGenerator.initialize(2048); // 可以根据需要调整密钥长度
        return keyPairGenerator.generateKeyPair();
    }


    // 使用公钥加密数据
    public static String encrypt(String data, String publicKeyStr) throws Exception {
        PublicKey publicKey = getPublicKey(publicKeyStr);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedBytes = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    // 使用私钥解密数据
    public static String decrypt(String encryptedData, String privateKeyStr) throws Exception {
        PrivateKey privateKey = getPrivateKey(privateKeyStr);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedData);
        byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
        return new String(decryptedBytes);
    }

    // 根据字符串形式的公钥获取PublicKey对象
    private static PublicKey getPublicKey(String publicKeyStr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(ALGORITHM);
        return keyFactory.generatePublic(keySpec);
    }

    // 根据字符串形式的私钥获取PrivateKey对象
    private static PrivateKey getPrivateKey(String privateKeyStr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        byte[] privateKeyBytes = Base64.getDecoder().decode(privateKeyStr);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(ALGORITHM);
        return keyFactory.generatePrivate(keySpec);
    }
    // 获取Base64编码的公钥字符串
    public static String getBase64EncodedPublicKey(PublicKey publicKey) {
        return Base64.getEncoder().encodeToString(publicKey.getEncoded());
    }

    // 获取Base64编码的私钥字符串
    public static String getBase64EncodedPrivateKey(PrivateKey privateKey) {
        return Base64.getEncoder().encodeToString(privateKey.getEncoded());
    }

    public static void main(String[] args) {
        try {
            // 生成密钥对
            KeyPair keyPair = generateKeyPair();

            // 获取公钥并转换为Base64编码字符串
            String publicKeyStr = getBase64EncodedPublicKey(keyPair.getPublic());

            // 获取私钥并转换为Base64编码字符串
            String privateKeyStr = getBase64EncodedPrivateKey(keyPair.getPrivate());

            System.out.println("生成的公钥（Base64编码）: " + publicKeyStr);
            System.out.println("生成的私钥（Base64编码）: " + privateKeyStr);

            // 假设这里已经有了生成好的公钥和私钥字符串（实际应用中可从配置文件、数据库等获取）
       //     String publicKeyStr = "25121824183835365506135167897474216570641114587048587851713034987896410215817528408631335537571162569175144049415127012439445013723485585260263401968849244923136270816521468002012856474564182491586008996276045225993278974034613617543122047495516006111333996496802509701312467157820017428911460179530401762697319722746563942798038156464518337112437340653518617716770490553340006883147835540308320645381849114489158442653580053874534814252964747455051706902117665092916439697137963822201441869162324436663139721238417503434352080561986760674007372684725090569097955039686254809767096479083206546481405662809380272463879";
        //    String privateKeyStr = "14621846948935715965508430038743823963365813447716074638808516099505753508435839619562114440402398587075787261622290002433779850290406299491169071945645275914262676813040136059581311476299658836100955386467945513916011206868644222976065283759043869159663019307727417070609946438424776306907970284696998264157302836804991357291420076773265919090864411369193361504417402822873295188559726585081209070461361135019752104399731867495276835576400397772565052152828170416419084879453075055006658361953859653155979135441709762647596116411958350200143745458582693886648497010856637436528608678549036145331451396764617311473873";

            // 要加密的数据
            String dataToEncrypt = "这是一段需要加密的测试数据";

            // 加密
            String encryptedData = encrypt(dataToEncrypt, publicKeyStr);
            System.out.println("加密后的数据: " + encryptedData);

            // 解密
            String decryptedData = decrypt(encryptedData, privateKeyStr);
            System.out.println("解密后的数据: " + decryptedData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
