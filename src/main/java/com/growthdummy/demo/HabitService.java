package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HabitService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Habit> items = new ArrayList<>();
    private long seq = 0;

    public List<Habit> findAll() {
        return items;
    }

    public Habit create(String name) {
        Habit item = new Habit(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Habit item) {
        System.out.println("created habit " + item.getId());
    }
}
