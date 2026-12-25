class Solution {
    public int flipLights(int n, int presses) {
         HashSet<String> set = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            if (count > presses)
                continue;

            if ((presses - count) % 2 != 0)
                continue;

            String s = "";

            for (int i = 1; i <= n; i++) {

                boolean on = false;

                if ((mask & 1) != 0)
                    on = !on;

                if ((mask & 2) != 0 && i % 2 == 0)
                    on = !on;

                if ((mask & 4) != 0 && i % 2 == 1)
                    on = !on;

                if ((mask & 8) != 0 && (i - 1) % 3 == 0)
                    on = !on;

                s += on ? "1" : "0";
            }

            set.add(s);
        }

        return set.size();
    }
}