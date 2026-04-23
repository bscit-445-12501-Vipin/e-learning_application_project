package com.r4mika.e_learning.Model

class Reel {

    var reelUrl: String = ""
    var caption: String = ""
    var profileLink: String? = null

    constructor()

    constructor(reelUrl: String, caption: String = "", profileLink: String? = null) {
        this.reelUrl = reelUrl
        this.caption = caption
        this.profileLink = profileLink
    }
}