class Solution {
    public int calPoints(String[] operations) {
        int[] stack = new int[operations.length];
        int i = 0;

        for (String op : operations) {
            if (op.equals("+")) stack[i] = stack[i - 1] + stack[i++ - 2];
            else if (op.equals("D")) stack[i] = 2 * stack[i++ - 1];
            else if (op.equals("C")) i--;
            else stack[i++] = Integer.parseInt(op);
        }

        int sum = 0;
        for (int j = 0; j < i; j++) sum += stack[j];
        return sum;
    }
}
