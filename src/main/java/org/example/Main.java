package org.example;

import org.example.service.DatabaseInitService;
import org.example.service.DatabasePopulateService;
import org.example.service.DatabaseQueryService;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            runAll();
            return;
        }

        switch (args[0].toLowerCase()) {
            case "init" -> new DatabaseInitService().init();
            case "populate" -> new DatabasePopulateService().populate();
            case "query" -> DatabaseQueryService.main(new String[0]);
            default -> runAll();
        }
    }

    private static void runAll() {
        new DatabaseInitService().init();
        new DatabasePopulateService().populate();
        DatabaseQueryService.main(new String[0]);
    }
}
