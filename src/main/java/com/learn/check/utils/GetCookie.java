package com.learn.check.utils;

import java.io.*;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

public class GetCookie {

    // 在resources文件夹下新建cookie.properties文件，将浏览器登录后的cookie复制到文件中
    public static Map<String, String> fromProperties(String filename) throws IOException {
        Properties properties = new Properties();
        properties.load(ClassLoader.getSystemResourceAsStream(filename));
        Map<String, String> cookie = new HashMap<>();
        properties.forEach((key, value) -> {
            cookie.put((String) key, (String) value);
        });
        return cookie;
    }

    // 从classpath目录下的文件中读取
    public static Map<String, String> fromClassPath(String name) {
        try(InputStream input = GetCookie.class.getClassLoader().getResourceAsStream(name)) {
            if(input == null) return Map.of();
            var reader = new InputStreamReader(input);
            var bf = new BufferedReader(reader);
            return bf.lines()
                    .filter(s -> s.charAt(0) != '#')
                    .collect(Collectors.toMap(s -> s.substring(0, s.indexOf("=")),
                            s -> s.substring(s.indexOf("=") + 1)));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 从 jar 所在目录下的文件中读取
    public static Map<String, String> fromJarPath(String name) throws Exception {
        Path jarDir = getJarDir();
        Path configPath = jarDir.resolve(name);
        try(BufferedReader reader = new BufferedReader(new FileReader(configPath.toFile()))) {
            return reader.lines()
                    .filter(s -> s.charAt(0) != '#')
                    .collect(Collectors.toMap(s -> s.substring(0, s.indexOf("=")),
                            s -> s.substring(s.indexOf("=") + 1)));
        }
    }

    public static Path getJarDir() throws Exception {
        URI uri = GetCookie.class.getProtectionDomain()
                .getCodeSource()
                .getLocation()
                .toURI();

        Path jarPath = Paths.get(uri);
        return jarPath.getParent();
    }
}
