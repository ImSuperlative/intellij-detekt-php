<?php

// ⚠ Cyclomatic complexity is 8 (threshold: 6)
function processOrder(Order $order): void
{
    if ($order->isPaid()) { // +1
        if ($order->hasShipping()) { // +1
            if ($order->isInternational()) { // +1
                // ...
            } elseif ($order->isExpress()) { // +1
                // ...
            }
        } elseif ($order->isDigital()) { // +1
            // ...
        }
    } elseif ($order->isPending()) { // +1
        if ($order->hasPaymentMethod()) { // +1
            // ...
        }
    }
}
