class Solution:
    def findDiagonalOrder(self, mat: list[list[int]]) -> list[int]:
        m =len(mat)
        n=len(mat[0])
        flag=True
        result=[0]*(m*n)
        r=0
        c=0
        for i in range(0,m*n):
            result[i]=mat[r][c]
            #up condition
            if flag:

                if(c==n-1):
                    r+=1
                    flag=False
                elif (r==0):
                    c+=1
                    flag=False
                else:
                    r-=1
                    c+=1
            else:
                #down condition
                if (r==m-1):
                    c+=1
                    flag=True
                elif(c==0):
                    r+=1
                    flag=True
                else:
                    r+=1
                    c-=1
        return result




