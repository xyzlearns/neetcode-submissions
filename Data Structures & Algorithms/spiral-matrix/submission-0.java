class Solution {
        public List<Integer> spiralOrder(int[][] matrix) {
                List<Integer> list = new ArrayList<>();

                        int n = matrix.length;
                                int m = matrix[0].length;
                                        int top = 0,right = m-1;
                                                int left = 0, buttom = n-1;
                                                        
                                                                while(top <= buttom && left <= right){
                                                                            
                                                                                        for(int i=left;i<=right;i++){
                                                                                                        list.add(matrix[top][i]);
                                                                                                                    }
                                                                                                                                top++;
                                                                                                                                            for(int i=top;i<=buttom;i++){
                                                                                                                                                            list.add(matrix[i][right]);
                                                                                                                                                                        }
                                                                                                                                                                                    right--;

                                                                                                                                                                                                if(top <= buttom){
                                                                                                                                                                                                                for(int i=right;i>=left;i--){
                                                                                                                                                                                                                                    list.add(matrix[buttom][i]);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    buttom--;
                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                            

                                                                                                                                                                                                                                                                                                        if(left <= right){
                                                                                                                                                                                                                                                                                                                        for(int i=buttom;i>=top;i--){
                                                                                                                                                                                                                                                                                                                                            list.add(matrix[i][left]);
                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                            left++;
                                                                                                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                                                                                                                                                                                                        
                                                                                                                                                                                                                                                                                                                                                                                                                                return list;
                                                                                                                                                                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                                                                                                                                                    }

