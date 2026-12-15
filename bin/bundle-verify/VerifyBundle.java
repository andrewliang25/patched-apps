import java.io.File;

/**
 * Checks the Ed25519 signature that Morphe patch bundles carry at their end, with the patcher's
 * own PatchBundleSignature (the check Morphe Manager runs), against a pinned public key.
 *
 * Run with the Morphe CLI jar on the classpath, which supplies the patcher:
 *   java -cp bundle-verify.jar:<morphe-cli.jar> VerifyBundle <bundle> <base64 public key>
 * Exit codes: 0 signed by the key, 2 changed after signing, 3 unsigned, 4 signed by another key,
 * 5 the CLI has no PatchBundleSignature (too old).
 *
 * Rebuild: javac --release 21 -cp <morphe-cli.jar> -d out VerifyBundle.java
 *          jar --create --file ../bundle-verify.jar -C out .
 */
public class VerifyBundle {
    public static void main(String[] args) {
        String signer;
        try {
            signer = app.morphe.patcher.patch.PatchBundleSignature.INSTANCE.verify(new File(args[0]));
        } catch (NoClassDefFoundError e) {
            System.err.println("the CLI jar has no PatchBundleSignature; use a newer morphe-cli");
            System.exit(5);
            return;
        } catch (SecurityException e) {
            System.err.println("changed after signing: " + e.getMessage());
            System.exit(2);
            return;
        }
        if (signer == null) {
            System.err.println("the bundle is not signed");
            System.exit(3);
        }
        String fp = app.morphe.patcher.patch.PatchBundleSignature.INSTANCE.fingerprint(signer);
        if (!signer.equals(args[1].trim())) {
            System.err.println("signed by " + fp + ", not by the pinned key");
            System.exit(4);
        }
        System.out.println("signed by " + fp);
    }
}
