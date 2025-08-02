package org.example;

import lombok.experimental.StandardException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Slf4j
public class Main {

    @StandardException
    public static class BoomException extends RuntimeException {

    }

    private static class Bomb {
        private int fuse = 1;

        public void tick(Object anything) {
            log.info(anything.toString());
            if (--fuse == 0) {
                throw new BoomException("boom");
            }
        }
    }

    public static void main(String... args) {
        Lib.liberals();

        MDC.setContextMap(Map.of("run", "maybe"));
        List<String> coll = List.of("foo", "bar", "baz");

        Iterator<String> collIt = coll.iterator();
        Bomb boomer = new Bomb();
        try {
            collIt.forEachRemaining(boomer::tick);
        } finally {
            collIt.forEachRemaining(log::error);
        }
    }
}