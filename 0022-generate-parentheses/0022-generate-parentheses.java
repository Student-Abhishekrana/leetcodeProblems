class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();

        char[] str = new char[2 * n];

        generate(result, n, 0, 0, 0, str);

        return result;
    }

    private void generate(List<String> result, int n, int index, int opening_tags, int closing_tags, char[] str) {

        if (index == 2 * n) {
            result.add(new String(str));
            return;
        }

        if (opening_tags < n) {
            str[index] = '(';
            generate(result, n, index + 1, opening_tags + 1, closing_tags, str);
        }

        if (closing_tags < n && closing_tags < opening_tags) {
            str[index] = ')';
            generate(result, n, index + 1, opening_tags, closing_tags + 1, str);

        }

    }
}