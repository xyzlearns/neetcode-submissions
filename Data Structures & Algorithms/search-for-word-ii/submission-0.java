class Solution {

        class TrieNode {
                TrieNode[] children = new TrieNode[26];
                        String word;
                            }

                                TrieNode root = new TrieNode();
                                    List<String> ans = new ArrayList<>();

                                        public List<String> findWords(char[][] board, String[] words) {

                                                // Build Trie
                                                        for (String word : words) {
                                                                    TrieNode curr = root;
                                                                                for (char ch : word.toCharArray()) {
                                                                                                int idx = ch - 'a';
                                                                                                                if (curr.children[idx] == null)
                                                                                                                                    curr.children[idx] = new TrieNode();
                                                                                                                                                    curr = curr.children[idx];
                                                                                                                                                                }
                                                                                                                                                                            curr.word = word;
                                                                                                                                                                                    }

                                                                                                                                                                                            int m = board.length;
                                                                                                                                                                                                    int n = board[0].length;

                                                                                                                                                                                                            for (int i = 0; i < m; i++) {
                                                                                                                                                                                                                        for (int j = 0; j < n; j++) {
                                                                                                                                                                                                                                        dfs(board, i, j, root);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                    return ans;
                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                            private void dfs(char[][] board, int r, int c, TrieNode node) {

                                                                                                                                                                                                                                                                                    if (r < 0 || c < 0 || r == board.length || c == board[0].length)
                                                                                                                                                                                                                                                                                                return;

                                                                                                                                                                                                                                                                                                        char ch = board[r][c];

                                                                                                                                                                                                                                                                                                                if (ch == '#')
                                                                                                                                                                                                                                                                                                                            return;

                                                                                                                                                                                                                                                                                                                                    TrieNode next = node.children[ch - 'a'];

                                                                                                                                                                                                                                                                                                                                            if (next == null)
                                                                                                                                                                                                                                                                                                                                                        return;

                                                                                                                                                                                                                                                                                                                                                                if (next.word != null) {
                                                                                                                                                                                                                                                                                                                                                                            ans.add(next.word);
                                                                                                                                                                                                                                                                                                                                                                                        next.word = null;      // prevent duplicates
                                                                                                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                                                                                                        board[r][c] = '#';

                                                                                                                                                                                                                                                                                                                                                                                                                dfs(board, r + 1, c, next);
                                                                                                                                                                                                                                                                                                                                                                                                                        dfs(board, r - 1, c, next);
                                                                                                                                                                                                                                                                                                                                                                                                                                dfs(board, r, c + 1, next);
                                                                                                                                                                                                                                                                                                                                                                                                                                        dfs(board, r, c - 1, next);

                                                                                                                                                                                                                                                                                                                                                                                                                                                board[r][c] = ch;
                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
