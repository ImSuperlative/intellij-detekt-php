<?php
class <warning descr="Class has 4 statements (threshold: 3)">TooManyStatements</warning>
{
    public function foo(): void
    {
        $a = 1;
        $b = 2;
    }

    public function bar(): void
    {
        $c = 3;
        $d = 4;
    }
}

class JustRight
{
    public function foo(): void
    {
        $a = 1;
    }

    public function bar(): void
    {
        $b = 2;
    }
}
