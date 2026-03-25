<?php
// Deprecated methods are excluded from count; threshold=2
class NotTooManyWithDeprecated
{
    public function one(): void {}
    public function two(): void {}

    /** @deprecated */
    public function old(): void {}
}
