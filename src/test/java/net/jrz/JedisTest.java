package net.jrz;

import net.jrz.util.JedisConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;

import java.util.Map;

public class JedisTest {
    private Jedis jedis;

    @BeforeEach
    void setUp(){
        // 1. 建立连接 -> 从连接池里面取
        jedis = JedisConnectionFactory.getJedis();

        // 2. 设置密码 -> 无密码就不做

        // 3. 选择库
        jedis.select(0);
    }

    @Test
    void testString(){
        String result = jedis.set("name", "hello world");
        System.out.println("result is " + result);
        String name = jedis.get("name");
        System.out.println("name = " + name);
    }

    @Test
    void testHash(){
        // 插入hash数据
        jedis.hset("user:1", "name", "jack");
        jedis.hset("user:1", "age", "21");

        // get
        Map<String, String> map = jedis.hgetAll("user:1");
        System.out.println(map);
    }

    @AfterEach
    void tearDown(){
        if (jedis != null){
            jedis.close();
        }
    }
}
