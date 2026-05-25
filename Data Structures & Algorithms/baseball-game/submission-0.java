class Solution {
    public int calPoints(String[] operations) {
            List<Integer> l = new ArrayList<>();
        
        for (int i = 0; i < operations.length; i++) {
            String op = operations[i];
            
            // ✅ parse numbers correctly
            if (!op.equals("+") && !op.equals("C") && !op.equals("D")) {
                l.add(Integer.parseInt(op));
            }
            
            // ✅ handle '+'
            else if (op.equals("+")) {
                int size = l.size();
                l.add(l.get(size - 1) + l.get(size - 2));
            }
            
            // ✅ handle 'C'
            else if (op.equals("C")) {
                l.remove(l.size() - 1);
            }
            
            // ✅ handle 'D'
            else if (op.equals("D")) {
                l.add(2 * l.get(l.size() - 1));
            }
        }
        
        int sum2 = 0;
        for (int i = 0; i < l.size(); i++) {
            sum2 += l.get(i);
        }
        return sum2;
    }
    }
