class Solution {
    public int calculate(String s) {
        Stack<Integer> st=new Stack<>();
        int n=s.length();
        int number=0;
        int result=0;
        int sign=1;
        for(int i=0;i< n;i++){
            if(Character.isDigit(s.charAt(i))){
                number = (number*10)+ (s.charAt(i)-'0');
            }
             else if(s.charAt(i)=='+'){
                result +=(sign * number);
                number=0;
                sign= 1;
                

            }
            else if(s.charAt(i)=='-'){
                 result +=(sign * number);
                number=0;
                sign= -1;
                

            }else if(s.charAt(i)=='(' ){
                st.push(result);
                st.push(sign);
                result=0;
                number=0;
                sign=1;

            }
            else if(s.charAt(i)==')'){
                result += (number * sign);
                number=0;
                
                int stacksign= st.peek();
                st.pop();
                int stackresult= st.peek();
                st.pop();

                result *= stacksign;
                result += stackresult;

            }

        }
         result +=(sign * number);
         return result;
    }
}