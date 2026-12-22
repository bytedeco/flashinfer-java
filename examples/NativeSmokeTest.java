import ai.flashinfer.FlashInfer;

public final class NativeSmokeTest {
    public static void main(String[] args) {
        System.out.println("version=" + FlashInfer.version());
        System.out.println("cuda=" + FlashInfer.cudaAvailable());
        try (FlashInfer bridge = new FlashInfer()) {
            float[] q = {1, 0, 0, 1};
            float[] k = {1, 0, 0, 1};
            float[] v = {2, 3, 4, 5};
            float[] output = bridge.attention(q, k, v, 2, 2, 1, 2, false, 0);
            StringBuilder result = new StringBuilder();
            for (float value : output) result.append(value).append(',');
            System.out.println("attention=" + result);
            System.out.println("address=" + bridge.address());
        }
    }
}
