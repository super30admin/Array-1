

 
var spiralOrder = function(matrix) { // 3*2

    let left=0;
    let top=0;
    let right=matrix[0].length-1;
    let bottom = matrix.length-1;   
    let result = [];
    let m=matrix.length;
    let n=matrix[0].length;
    
    while(left<=right && top<=bottom){
        for(let i=left;i<=right;i++) {
            result.push(matrix[top][i]);
        }
        top++;
    
        for(let i=top;i<=bottom;i++) {
            result.push(matrix[i][right]);
        }
        right--
    
        if(result.length === m*n) {
            break;
        }
    
        for(let i=right;i>=left;i--) {
            result.push(matrix[bottom][i]);
        }
        bottom--;
    
        
        for(let i=bottom;i>=top;i--) {
            result.push(matrix[i][left]);
        }
        left++;
    
    }
    return result;
    };