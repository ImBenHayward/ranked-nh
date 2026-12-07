# Ranked NH

Find an NH opponent in Emir's Arena, play a best-of-three match and track your results in RuneLite.

The queue uses the Arena's default Max/Med items and quantity limits at 126 combat. Any item can be left out. Choose EU or US before searching. After 30 seconds, the queue can match you with someone from the other region.

![The Ranked NH sidebar showing match acceptance, manual world selection and arrival checks. The players and results are sample data.](docs/sidebar.png)

*Matchmaking in the sidebar, shown with sample players.*

## Getting started

Install **Ranked NH** from RuneLite's Plugin Hub and open its sidebar.

1. Click **Join Discord** in the sidebar, or join the [Ranked NH Discord](https://discord.gg/3fsrUg6VR).
2. Run `/nh register` and enter your RuneScape name in the **name** field. New names register automatically; you do not need moderator approval.
3. Copy the access key from Discord's private reply and paste it into the plugin's access-key box. Each key belongs to one RuneScape character. Keep it private.
4. Log into that character, read the match-data notice, tick **Share match observations**, then click **Connect**.

If a name already has an account that is not linked to your Discord, a moderator must help link it. New players can sign up immediately.

### Service URL during the RuneLite update

The direct-server update is awaiting Plugin Hub approval. **Until that update reaches your RuneLite installation**, open RuneLite's plugin settings, find **Ranked NH**, click its settings cog and set **Service URL** to:

```text
https://ranked-nh-api.onrender.com
```

Then reconnect with the same key. Once RuneLite installs the update, the official server is selected automatically, including when the old `https://ranked-nh.vercel.app` address is saved. You will not need to enter a URL. Custom operator addresses stay as configured.

## Playing a match

1. Choose EU or US. On your first visit, use **Open world switcher**, select the suggested Arena world and open **Supplies → Max/Med kit**. Fix any listed differences; **Find a match** unlocks once the check passes. The check is remembered for that character. **Cancel search** leaves the queue.
2. Accept the matchup in the sidebar. You can enable a sound and RuneLite notification for new matches.
3. Once both players accept, click **Open world switcher**, then select the assigned Arena world yourself. The plugin marks your opponent when they are nearby.
4. Challenge that player through the Arena, then select **Max/Med**. **Allowed & missing only** shows approved items still below their quantity limit. Catalogue +counts show optional additions; warning outlines on your kit mark forbidden items, excess quantities or incorrect settings. Any default item can be left out, and players can bring different subsets. Worn and carried copies count together toward the default limits. Ancient Magicks and all runes enabled are required. Follow **Opponent's kit**, then **Confirm** when both kits pass.
5. Play until one player has won two fights. Wait for both round reports before starting the next fight.

First-time setup marks the supplies crate with an outline and a ground arrow. Use **Redo kit setup** while idle to repeat that check for your character without resetting ratings or history.

The plugin does not challenge players, change your loadout, click confirmation buttons or perform combat actions. **Copy Load-out** copies the opponent's current kit, so it is only useful when that kit is correct. Ranked NH does not provide a reset-to-default button.

## Results and ranks

Match history lives in the sidebar. After a completed match, a report appears in the middle of the game view. Close it with its close button or Escape. You can reopen it with **Show match report**.

Five completed rated series determine your first rank. Divisions run from **III to II to I**, with I highest within each gem. Rank changes use the service's recorded match results. Everyone starts Unranked with a hidden 1500 rating. Fixed thresholds put 1500 at Sapphire II after placements; joining players do not move the thresholds.

Ratings earned during the Beta season reset before Season 1.

**Preview ranks** lets you try a promotion or first-rank reveal between matches. Previews use sample data and never change your results. Sound, volume and reduced motion are available in the plugin settings.

![A sample rank promotion to Diamond I, showing the match score, rating gain and progress towards the next rank.](docs/rank-promotion.png)

*A rank promotion in the plugin's preview mode.*

![A sample first-rank reveal after placements, showing the rank badge and rating.](docs/placements.png)

*Your first-rank reveal after placements, shown with sample results.*

## If something goes wrong

- **The queue is quiet:** both players need to be connected to the same service and searching. Cross-region matching opens after 30 seconds. The allowed rating gap also widens while you wait, so players with different ratings can take longer to match.
- **The queue button is unavailable:** check that you are on the character registered to your key and have completed the supplies-crate kit check. Any queue cooldown is shown with its reason and end time.
- **Kit issue:** hover a red outline to see what to remove or change. Missing items are allowed. Substitutions outside the default list and quantities above its limits are not. Both players are checked independently.
- **A match is under review:** return to the lobby and contact the organiser in the [Ranked NH Discord](https://discord.gg/3fsrUg6VR).
- **The service disconnects:** check the Service URL guidance above, then reconnect with the same NH key. Keys expire after 30 days; use `/nh key` in Discord for a replacement. Replacing a key keeps your rank and results and invalidates the old key.

Report plugin bugs through [GitHub issues](https://github.com/ImBenHayward/ranked-nh/issues). Include what you clicked, what happened and any visible error. Do not post access keys, game-login files or unredacted logs.

## Data and privacy

Connecting sends your NH access key to the configured service. After you opt in, it receives your queue and match actions, both matched players' Arena kits, and observations used to compare round results. Other enrolled players can see your NH rank.

Read [the data policy](PRIVACY.md) for the fields, retention and local storage details. The service is operated separately from RuneLite. RuneLite does not verify match results or operate the ladder.

## Contributing and licence

See [CONTRIBUTING.md](CONTRIBUTING.md) for development instructions. The entire repository, including the rank artwork and original reveal audio, uses the [BSD 2-Clause licence](LICENSE). See [asset notices](ASSET-LICENSE.md) for origins and attribution.
