<?php
// Threshold: 5 lines — class has 8 non-blank lines, should trigger
class <warning descr="Class has 8 lines (threshold: 5)">TooManyLines</warning>
{
    public function foo(): void
    {
        $a = 1;
        $b = 2;
    }
}

class SmallEnough
{
    public function foo(): void {}
}