
    // Sort keys by their tally, highest first
    for (int i = 0; i < keys.length; i++) {
        for (int j = 0; j < keys.length - i - 1; j++) {

            if (tallys.get(keys[j]) < tallys.get(keys[j + 1])) {

                int temp = keys[j];
                keys[j] = keys[j + 1];
                keys[j + 1] = temp;

            }
        }
    }

    // Print sorted results
    for (int key : keys) {
        Sys