class Solution {
        public int maxAreaOfIsland(int[][] grid) {
                HashSet<String> visited = new HashSet<>();
                        int max_size=0;
                                for(int r=0;r<grid.length;r++){
                                            for(int c=0;c<grid[0].length;c++){
                                                            
                                                                            int curr_size = explore(grid,r,c,visited);
                                                                                            if(curr_size>max_size) max_size=curr_size;
                                                                                                        }
                                                                                                                }
                                                                                                                        return max_size;
                                                                                                                            }

                                                                                                                                public int explore(int[][] grid,int r,int c,HashSet<String> visited){

                                                                                                                                        

                                                                                                                                                boolean rInBounds = r>=0 && r<grid.length;
                                                                                                                                                        boolean cInBounds = c>=0 && c<grid[0].length; 

                                                                                                                                                                if(!rInBounds || !cInBounds) return 0;

                                                                                                                                                                        if(grid[r][c]==0) return 0;

                                                                                                                                                                                String pos = r+","+c;
                                                                                                                                                                                        int size = 1;
                                                                                                                                                                                                if(visited.contains(pos)) return 0;
                                                                                                                                                                                                        visited.add(pos);

                                                                                                                                                                                                                size += explore(grid,r+1,c,visited);
                                                                                                                                                                                                                        size += explore(grid,r-1,c,visited);
                                                                                                                                                                                                                                size += explore(grid,r,c+1,visited);
                                                                                                                                                                                                                                        size += explore(grid,r,c-1,visited);

                                                                                                                                                                                                                                                return size;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    }

