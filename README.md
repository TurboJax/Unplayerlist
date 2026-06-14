# UnPlayerlist

Just a small thing I made for fun for my personal server.

It registers a PlaceholderExpansion that returns a formatted string listing each offline player's username.  No matter the parameters, it will always return the same thing.

For example: `%unplayerlist_whatever%`

The string is formatted like this:
```
- Player1
- Player2
```

I hooked it up to a DiscordSRV canned response so my friends could type `unplayerlist` and list all the players online.