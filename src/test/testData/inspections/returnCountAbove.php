<?php
// Threshold: 2 — 3 return statements should trigger
function <warning descr="Function has 3 return statements (max: 2)">tooManyReturns</warning>(int $x): string
{
    if ($x < 0) {
        return 'negative';
    }
    if ($x === 0) {
        return 'zero';
    }
    return 'positive';
}

class Foo {
    public function <warning descr="Function has 4 return statements (max: 2)">classify</warning>(int $value): string
    {
        if ($value < 0) {
            return 'negative';
        }
        if ($value === 0) {
            return 'zero';
        }
        if ($value < 10) {
            return 'small';
        }
        return 'large';
    }
}
