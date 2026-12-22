import ai.flashinfer.QwenModel;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Stress runner for the native Qwen inference path: 100 distinct Chinese
 * prompts are tokenized, run through the model and decoded back to UTF-8 text.
 *
 * <pre>
 * java -Dflashinfer.library.path=build/libflashinfer_java.so \
 *      -cp build/classes:build/test-classes QwenStressTest \
 *      /home/muller/models/Qwen3-0.6B [maxNewTokens] [workers]
 * </pre>
 */
public final class QwenStressTest {
    private static final String[] PROMPTS = {
        "你好，请介绍一下你自己。",
        "中国的首都是哪里？",
        "请用一句话解释什么是机器学习。",
        "写一个关于春天的短句。",
        "长城位于哪个国家？",
        "请把“你好世界”翻译成英文。",
        "水的化学式是什么？",
        "太阳系中最大的行星是哪一颗？",
        "请列举三种常见的水果。",
        "一加一等于几？",
        "请解释什么是人工智能。",
        "长江是中国最长的河流吗？",
        "请写一句鼓励的话。",
        "北京和上海哪个城市更靠北？",
        "请说明什么是量子计算。",
        "熊猫主要生活在哪里？",
        "请用中文数到十。",
        "什么是光合作用？",
        "请推荐一本适合初学者的书。",
        "珠穆朗玛峰有多高？",
        "请描述一下下雨天的场景。",
        "为什么天空是蓝色的？",
        "请解释什么是区块链。",
        "唐诗中你最喜欢哪一首？",
        "请给出一个健康早餐的例子。",
        "秦始皇统一了中国吗？",
        "什么是深度学习？",
        "请用三个词形容大海。",
        "黄河发源于哪里？",
        "请解释什么是操作系统。",
        "猫和狗哪个寿命更长？",
        "请写一副简短的对联。",
        "什么是气候变暖？",
        "请解释“守株待兔”这个成语。",
        "中国的四大发明是什么？",
        "请说明什么是疫苗。",
        "火星上有生命吗？",
        "请用中文介绍杭州。",
        "什么是比特币？",
        "请解释什么是云计算。",
        "端午节人们吃什么？",
        "请写一句关于友情的诗。",
        "为什么月亮会有阴晴圆缺？",
        "请解释什么是开源软件。",
        "围棋起源于哪个国家？",
        "请说明什么是地震。",
        "如何学好一门外语？",
        "请解释什么是通货膨胀。",
        "茶和咖啡哪个更提神？",
        "请描述一下秋天的景色。",
        "什么是DNA？",
        "请解释什么是算法。",
        "中国有多少个省级行政区？",
        "请写一段关于家乡的话。",
        "什么是温室效应？",
        "请说明什么是神经网络。",
        "孔子是哪个时代的人？",
        "请解释什么是大数据。",
        "雪是怎么形成的？",
        "请推荐一个周末的旅行目的地。",
        "什么是职业道德？",
        "请解释“画蛇添足”的意思。",
        "为什么有些人会晕车？",
        "请说明什么是垃圾分类。",
        "什么是相对论？",
        "请写一句新年祝福。",
        "四季是怎么形成的？",
        "请解释什么是浏览器。",
        "中秋节的传统习俗有哪些？",
        "什么是抗生素？",
        "请解释什么是编译器。",
        "如何保持专注？",
        "请说明什么是太阳能。",
        "鲸鱼是鱼吗？",
        "请解释什么是心理学。",
        "什么是联合国？",
        "请写一句关于读书的名言。",
        "为什么人会做梦？",
        "请解释什么是半导体。",
        "世界上最长的河流是哪条？",
        "请说明什么是密码学。",
        "什么是自由贸易？",
        "请解释什么是碳中和。",
        "樱花在哪个季节开放？",
        "请说明什么是图灵测试。",
        "什么是湿地？",
        "请解释什么是供应链。",
        "为什么冬天白天更短？",
        "请说明什么是免疫系统。",
        "什么是交响乐？",
        "请解释什么是迁移学习。",
        "大米的主要产区在哪里？",
        "请写一个简短的笑话。",
        "什么是城市规划？",
        "请解释什么是知识图谱。",
        "为什么海水是咸的？",
        "请说明什么是可再生能源。",
        "什么是博物馆？",
        "请解释什么是强化学习。",
        "请用一句话总结今天的任务。"
    };

    public static void main(String[] args) throws Exception {
        String modelDir = args.length > 0 ? args[0] : "/home/muller/models/Qwen3-0.6B";
        int maxNewTokens = args.length > 1 ? Integer.parseInt(args[1]) : 8;
        int workers = args.length > 2 ? Integer.parseInt(args[2]) : 1;

        if (PROMPTS.length != 100) throw new AssertionError("expected exactly 100 prompts, got " + PROMPTS.length);

        System.out.println("loading " + modelDir);
        final QwenModel model = QwenModel.load(modelDir, true, 0, 2048);
        System.out.println("device=" + model.device() + " cuda=" + model.onCuda()
                + " vocab=" + model.vocabSize() + " eos=" + model.eosId());

        // Tokenizer round-trip for every prompt must reproduce the UTF-8 bytes.
        int tokenizerChecks = 0;
        for (String prompt : PROMPTS) {
            int[] ids = model.encode(prompt);
            String decoded = model.decode(ids);
            if (!decoded.equals(prompt)) {
                throw new AssertionError("tokenizer round-trip failed for: " + prompt
                        + " -> " + decoded + " (ids=" + java.util.Arrays.toString(ids) + ")");
            }
            tokenizerChecks++;
        }
        System.out.println("tokenizer round-trip ok for " + tokenizerChecks + " prompts");

        final AtomicInteger failures = new AtomicInteger();
        final List<String> problems = java.util.Collections.synchronizedList(new ArrayList<>());
        final long start = System.nanoTime();
        List<Thread> threads = new ArrayList<>();
        final int perWorker = (PROMPTS.length + workers - 1) / workers;
        for (int w = 0; w < workers; w++) {
            final int from = w * perWorker;
            final int to = Math.min(PROMPTS.length, from + perWorker);
            Thread thread = new Thread(() -> {
                for (int i = from; i < to; i++) {
                    String prompt = PROMPTS[i];
                    try {
                        int[] promptIds = model.encodeChat(prompt);
                        int[] generated = model.generate(promptIds, maxNewTokens, 0.0, 0, 1.0, i);
                        String answer = model.decode(generated);
                        // Answers must be valid UTF-8 text (Java already replaced bad sequences).
                        byte[] raw = answer.getBytes(StandardCharsets.UTF_8);
                        new String(raw, StandardCharsets.UTF_8);
                        System.out.printf("[%3d] %s%n      -> %s%n", i, prompt, answer.replace("\n", " "));
                    } catch (Throwable t) {
                        failures.incrementAndGet();
                        problems.add(i + ": " + prompt + " :: " + t);
                    }
                }
            });
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) thread.join();
        double seconds = (System.nanoTime() - start) / 1e9;
        model.close();

        System.out.printf("%nran %d prompts in %.2fs (%.2f prompts/s), failures=%d%n",
                PROMPTS.length, seconds, PROMPTS.length / seconds, failures.get());
        for (String problem : problems) System.out.println("FAILED " + problem);
        if (failures.get() != 0) System.exit(1);
    }
}
