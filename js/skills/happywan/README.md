<p align="center">
  <a href="https://github.com/runapi-ai/happywan">
    <h3 align="center">HappyWan API Skill for RunAPI</h3>
  </a>
</p>

<p align="center">
  Install this agent skill to generate, edit, and extend videos with Alibaba HappyWan and HappyWan Prime through RunAPI.
</p>

<div align="center">

[![skills.sh](https://www.skills.sh/b/runapi-ai/happywan)](https://www.skills.sh/runapi-ai/happywan/happywan)
[![ClawHub](https://img.shields.io/badge/ClawHub-runapi--happywan-111827)](https://clawhub.ai/runapi-ai/runapi-happywan)
[![License](https://img.shields.io/github/license/runapi-ai/happywan)](https://github.com/runapi-ai/happywan/blob/main/LICENSE)

</div>
<br/>

```bash
npx skills add runapi-ai/happywan -g
```

Or paste this prompt to your AI agent:

```text
Install the happywan skill for me:

1. Clone https://github.com/runapi-ai/happywan
2. Copy the skills/happywan/ directory into your
   user-level skills directory (e.g. ~/.claude/skills/
   for Claude Code, ~/.codex/skills/ for Codex, or the
   configured Gemini CLI skills directory).
3. Verify that SKILL.md is present.
4. Confirm the install path when done.
```

The canonical agent instructions are in `skills/happywan/SKILL.md` and cover Claude Code, Codex, Gemini CLI, Cursor, and compatible skill hosts.

## Quick Example

```shell
runapi happywan text-to-video --input-file request.json
```

Use the target-language SDK for application integration. Use the CLI for one-off jobs and manual testing.

## Variants

- `happywan`: generate, edit, or extend 2-45 second videos with synchronized audio in 480p, 720p, or 1080p.
- `happywan-prime`: higher-fidelity tier supporting the same unified video generation, multi-reference, edit, and extend workflows in 480p, 720p, or 1080p.

## Links

- [Model reference](https://runapi.ai/models/happywan)
- [API reference](https://runapi.ai/docs/api/happywan/text-to-video)
- [SDK repository](https://github.com/runapi-ai/happywan-sdk)
- [HappyWan pricing and rate limits](https://runapi.ai/models/happywan/happywan)
- [HappyWan Prime pricing and rate limits](https://runapi.ai/models/happywan/prime)

## License

Licensed under the Apache License, Version 2.0.
