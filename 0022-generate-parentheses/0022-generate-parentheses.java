class Solution {

    public List<String> generateParenthesis(int n) {
        if (n-- == 1) {
            return List.of("()");
        }
        List<String> res = new ArrayList<>();

        generate(n, n, "(", res);

        return res;
    }

    private void generate(int opening_tags, int closing_tags, String str, List<String> res) {
        if (opening_tags == 0 && closing_tags == 0) {
            res.add(str + ")");
            return;
        }

        //for opening tags;
        if (opening_tags > 0) {
            generate(opening_tags - 1, closing_tags, str + "(", res);
        }

        //for cosing tags
        if (closing_tags >= 0 && closing_tags >= opening_tags) {
            generate(opening_tags, closing_tags - 1, str + ")", res);
        }

    }
}