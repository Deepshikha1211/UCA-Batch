import java.util.*;

class LargestRectangleHistogram {
    public static int largestRectangleArea(int[] heights) {

        //we have to find pse and nse for each bar to calculate its width

        int n=heights.length;
        int max=0;
        Stack<Integer> st= new Stack<>();

        for(int r=0;r<n;r++){
            while(!st.isEmpty() && heights[r]<=heights[st.peek()]){
                //jaha pe hmara current element stack ke top se chhota hua iska mtlb jo stack ke top pe pda h hme uska nse mil gya
                int i=st.pop();
                //ab jo isse pichla element hoga vo isse chhota hoga...tbhi hmne ise push kiya tha kyuki ye apne pichle vale se bda tha
                //to co iska pse hai
                //agar stack empty hau mtlb koi pse niii to hm -1 lenge
                int l=(st.isEmpty())? -1 :  st.peek();

                int width = r-l-1;
                int area=width*heights[i];
                max=Math.max(area,max);
            }

            //agar curr element pichle se joki stack ke top pe h usse bda h use stack me push krdo as it will contribute in width
            st.push(r);
        }

        //ab aisa ho skta h stack me kych elements bach jaye ye vo h jinka koi nse nhi h...to inke liye nse hm n lenge

        while(!st.isEmpty()){
            int i=st.pop();
            int l=(st.isEmpty() ? -1 : st.peek());

             int width = n-l-1;
                int area=width*heights[i];
                max=Math.max(area,max);
            

            
        }
        return max;
    }


    public static void main(String[] args){

        int[]heights = {2,1,5,6,2,3};
        int res = largestRectangleArea(heights);
        System.out.println("Largest Rectangle Area is "+res);
    }
}
