class Solution {
    List<String> res = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        if (n-- == 1) {
            return List.of("()");
        }

        generate(n, n, "(");

        return res;
    }

    private void generate(int opening_tags, int closing_tags, String str) {
        if (opening_tags == 0 && closing_tags == 0) {
            res.add(str + ")");
            return;
        }

        //for opening tags;
        if (opening_tags > 0) {
            generate(opening_tags - 1, closing_tags, str + "(");
        }

        //for cosing tags
        if (closing_tags >= 0 && closing_tags >= opening_tags) {
            generate(opening_tags, closing_tags - 1, str + ")");
        }

    }
}