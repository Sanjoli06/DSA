class Solution {
    public String convert(String s, int numRows) {
        List<List<Character>> arr=new ArrayList();
        for(int r=0;r<numRows;r++){
            arr.add(new ArrayList());
        }

        int i=0;
        int n=s.length();

        while(i<n){
            for(int down=0;down<numRows && i<n ; down++){
                arr.get(down).add(s.charAt(i++));
            }
            for(int up=numRows-2;up>0&&i<n;up--){
                arr.get(up).add(s.charAt(i++));
            }
        }

        String ans="";
        for(i=0;i<numRows;i++){
            for(int j=0;j<arr.get(i).size();j++){
                ans+=arr.get(i).get(j);
            }
        }

        return ans;
    }
}

// ---OR

// class Solution {
//     public String convert(String s, int numRows) {
//         if (numRows == 1 || numRows >= s.length()) {
//             return s;
//         }

//         StringBuilder[] rows=new StringBuilder[numRows];
//         for (int i = 0; i < numRows; i++) {
//             rows[i] = new StringBuilder();
//         }

//         int currRow=0;
//         int direction=1;

//         for(int i=0;i<s.length();i++){
//             rows[currRow].append(s.charAt(i));
//             if(currRow==0) direction =1;
//             else if(currRow==numRows-1) direction=-1;
//             currRow+=direction;
//         }

//         StringBuilder result = new StringBuilder();

//         for(int i=0;i<numRows;i++){
//             result.append(rows[i]);
//         }
//         return result.toString();
//     }
// }