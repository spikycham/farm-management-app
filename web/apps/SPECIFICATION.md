# SPECIFICATION

I would like trying hard to follow these specifications, but sometimes I may forget.

1. typescript import should be grouped by `Types, Third Party Libs, Monorepo Pacakges, Styles` and split with an empty line. For example:

```typescript
import type { RequestAuthLogin } from "@web/service/dtos/auth";
import type { ResponseUser } from "@web/service/dtos/user";

import { useState } from "react";
import { useNavigate } from "react-router";

import service from "@web/service";

import styles from "./index.module.css";
```
