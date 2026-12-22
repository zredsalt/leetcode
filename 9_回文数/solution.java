class <span style="color:rgb(69, 176, 118)">Solution</span> {

public <span style="color:rgb(69, 176, 118)">boolean</span> <span style="color:rgb(222, 60, 54)">isPalindrome</span>(<span style="color:rgb(69, 176, 118)">int</span> x) {

<span style="color:rgb(69, 176, 118)">int</span> copy = x ;

<span style="color:rgb(69, 176, 118)">int</span> right , left ;

<span style="color:rgb(69, 176, 118)">int</span> num = <span style="color:rgb(69, 176, 118)">0</span> ;

<span style="color:rgb(154, 56, 215)">if</span>(copy>=<span style="color:rgb(69, 176, 118)">0</span>){

<span style="color:rgb(154, 56, 215)">while</span>(copy/<span style="color:rgb(69, 176, 118)">10</span>>=<span style="color:rgb(69, 176, 118)">1</span>){

num = num + copy % <span style="color:rgb(69, 176, 118)">10</span> ;

num = num * <span style="color:rgb(69, 176, 118)">10</span>;

copy = copy / <span style="color:rgb(69, 176, 118)">10</span>;

}

num += copy ;

<span style="color:rgb(154, 56, 215)">if</span>(num==x) <span style="color:rgb(154, 56, 215)">return</span> true;

<span style="color:rgb(154, 56, 215)">else</span> <span style="color:rgb(154, 56, 215)">return</span> false;

}

<span style="color:rgb(154, 56, 215)">else</span> <span style="color:rgb(154, 56, 215)">return</span> false;

}

}
