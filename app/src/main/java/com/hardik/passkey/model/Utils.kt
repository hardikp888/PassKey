package com.hardik.passkey.model

import com.hardik.passkey.R

object Utils {

    fun getPortals(): ArrayList<Portal> {
        val list: ArrayList<Portal> = ArrayList()
        list.add(Portal(1, "Alipay", R.mipmap.ic_alipay))
        list.add(Portal(2, "Amazon", R.drawable.amazon))
        list.add(Portal(3, "Baidu", R.mipmap.ic_baidu))
        list.add(Portal(4, "Blogger", R.drawable.blogger))
        list.add(Portal(5, "Ebay", R.drawable.ebay))
        list.add(Portal(6, "EPFO", R.mipmap.ic_epfo))
        list.add(Portal(7, "Evernote", R.drawable.evernote))
        list.add(Portal(8, "Facebook", R.drawable.facebook))
        list.add(Portal(9, "Flipkart", R.mipmap.ic_flipkart))
        list.add(Portal(10, "Git", R.drawable.github))
        list.add(Portal(11, "Gmail", R.drawable.gmail))
        list.add(Portal(12, "Google", R.drawable.google))
        list.add(Portal(13, "HDFC", R.mipmap.ic_hdfc_icon))
        list.add(Portal(14, "ICICI", R.mipmap.ic_icici_bank))
        list.add(Portal(15, "Income Tax", R.mipmap.ic_income_tax))
        list.add(Portal(16, "Instagram", R.drawable.instagram))
        list.add(Portal(17, "Kotak", R.mipmap.ic_kotak_bank))
        list.add(Portal(18, "LinkedIn", R.drawable.linkedin))
        list.add(Portal(19, "Netflix", R.mipmap.ic_netflix))
        list.add(Portal(20, "Nokri", R.mipmap.ic_nokri))
        list.add(Portal(21, "Ola", R.mipmap.ic_ola))
        list.add(Portal(22, "OYO", R.mipmap.ic_oyo))
        list.add(Portal(23, "PayPal", R.drawable.paypal))
        list.add(Portal(24, "Paytm", R.mipmap.ic_paytm))
        list.add(Portal(25, "Pinterest", R.drawable.pinterest))
        list.add(Portal(26, "Quora", R.mipmap.ic_quora))
        list.add(Portal(27, "Reddit", R.mipmap.ic_reddit))
        list.add(Portal(28, "SBI", R.mipmap.ic_sbi_bank))
        list.add(Portal(29, "ShopClues", R.mipmap.ic_shop_clues))
        list.add(Portal(30, "Skype", R.drawable.skype))
        list.add(Portal(31, "Snapdeal", R.mipmap.ic_snapdeal))
        list.add(Portal(32, "Spotify", R.drawable.spotify))
        list.add(Portal(33, "Tencent QQ", R.mipmap.ic_tencent_qq))
        list.add(Portal(34, "Twitter", R.drawable.twitter))
        list.add(Portal(35, "Uber", R.mipmap.ic_uber))
        list.add(Portal(36, "Yahoo", R.mipmap.ic_yahoo))
        list.add(Portal(37, "Whatsup", R.drawable.whatsapp))
        list.add(Portal(38, "Airbnb", R.drawable.airbnb))
        list.add(Portal(39, "Android", R.drawable.android))
        list.add(Portal(40, "Apple", R.drawable.apple))
        list.add(Portal(41, "Authy", R.drawable.authy))
        list.add(Portal(42, "Backbone", R.drawable.backbone))
        list.add(Portal(43, "Badoo", R.drawable.badoo))
        list.add(Portal(44, "Bing", R.drawable.bing))
        list.add(Portal(45, "Bitbucket", R.drawable.bitbucket))
        list.add(Portal(46, "Bitcoin", R.drawable.bitcoin))
        list.add(Portal(47, "Bluetooth", R.drawable.bluetooth))
        list.add(Portal(48, "CloudFlare", R.drawable.cloudflare))
        list.add(Portal(49, "Codepen", R.drawable.codepen))
        list.add(Portal(50, "Delicious", R.drawable.delicious))
        list.add(Portal(51, "Digidentity", R.drawable.digidentity))
        list.add(Portal(52, "Digitalocean", R.drawable.digitalocean))
        list.add(Portal(53, "Discord", R.drawable.discord))
        list.add(Portal(54, "Disqus", R.drawable.disqus))
        list.add(Portal(55, "Docker", R.drawable.docker))
        list.add(Portal(56, "Dribbble", R.drawable.dribbble))
        list.add(Portal(57, "dropbox", R.drawable.dropbox))
        list.add(Portal(58, "duckduckgo", R.drawable.duckduckgo))
        list.add(Portal(59, "flickr", R.drawable.flickr))
        list.add(Portal(60, "ghost", R.drawable.ghost))
        list.add(Portal(61, "gitlab", R.drawable.gitlab))
        list.add(Portal(62, "go", R.drawable.go))
        list.add(Portal(63, "google_play", R.drawable.google_play))
        list.add(Portal(64, "google_plus", R.drawable.google_plus))
        list.add(Portal(65, "hackernews", R.drawable.hackernews))
        list.add(Portal(66, "heroku", R.drawable.heroku))
        list.add(Portal(67, "html5", R.drawable.html5))
        list.add(Portal(68, "ibm", R.drawable.ibm))
        list.add(Portal(69, "intel", R.drawable.intel))
        list.add(Portal(70, "keybase", R.drawable.keybase))
        list.add(Portal(71, "kickstarter", R.drawable.kickstarter))
        list.add(Portal(72, "ko_fi", R.drawable.ko_fi))
        list.add(Portal(73, "laravel", R.drawable.laravel))
        list.add(Portal(74, "lastpass", R.drawable.lastpass))
        list.add(Portal(75, "line", R.drawable.line))
        list.add(Portal(76, "linux", R.drawable.linux))
        list.add(Portal(77, "lock", R.drawable.lock))
        list.add(Portal(78, "mail", R.drawable.mail))
        list.add(Portal(79, "mailchimp", R.drawable.mailchimp))
        list.add(Portal(80, "mastodon", R.drawable.mastodon))
        list.add(Portal(81, "medium", R.drawable.medium))
        list.add(Portal(82, "meetup", R.drawable.meetup))
        list.add(Portal(83, "nhs", R.drawable.nhs))
        list.add(Portal(84, "npm", R.drawable.npm))
        list.add(Portal(85, "opensource", R.drawable.opensource))
        list.add(Portal(86, "patreon", R.drawable.patreon))
        list.add(Portal(87, "pdf", R.drawable.pdf))
        list.add(Portal(88, "phone", R.drawable.phone))
        list.add(Portal(89, "plex", R.drawable.plex))
        list.add(Portal(90, "raspberry_pi", R.drawable.raspberry_pi))
        list.add(Portal(91, "rss", R.drawable.rss))
        list.add(Portal(92, "samsunginternet", R.drawable.samsunginternet))
        list.add(Portal(93, "sass", R.drawable.sass))
        list.add(Portal(94, "slack", R.drawable.slack))
        list.add(Portal(95, "slideshare", R.drawable.slideshare))
        list.add(Portal(96, "snapchat", R.drawable.snapchat))
        list.add(Portal(97, "soundcloud", R.drawable.soundcloud))
        list.add(Portal(98, "spotify", R.drawable.spotify))
        list.add(Portal(99, "stackoverflow", R.drawable.stackoverflow))
        list.add(Portal(100, "steam", R.drawable.steam))
        list.add(Portal(101, "strava", R.drawable.strava))
        list.add(Portal(102, "symantec", R.drawable.symantec))
        list.add(Portal(103, "telegram", R.drawable.telegram))
        list.add(Portal(104, "tox", R.drawable.tox))
        list.add(Portal(105, "trello", R.drawable.trello))
        list.add(Portal(106, "tumblr", R.drawable.tumblr))
        list.add(Portal(107, "twilio", R.drawable.twilio))
        list.add(Portal(108, "ubuntu", R.drawable.ubuntu))
        list.add(Portal(109, "unicode", R.drawable.unicode))
        list.add(Portal(110, "upwork", R.drawable.upwork))
        list.add(Portal(111, "vimeo", R.drawable.vimeo))
        list.add(Portal(112, "vk", R.drawable.vk))
        list.add(Portal(113, "w3c", R.drawable.w3c))
        list.add(Portal(114, "wechat", R.drawable.wechat))
        list.add(Portal(115, "wifi", R.drawable.wifi))
        list.add(Portal(116, "Wikipedia", R.drawable.wikipedia))
        list.add(Portal(117, "Windows", R.drawable.windows))
        list.add(Portal(118, "Wire", R.drawable.wire))
        list.add(Portal(119, "Wordpress", R.drawable.wordpress))
        list.add(Portal(120, "Workato", R.drawable.workato))
        list.add(Portal(121, "Yammer", R.drawable.yammer))
        list.add(Portal(122, "Yarn", R.drawable.yarn))
        list.add(Portal(123, "Yelp", R.drawable.yelp))
        list.add(Portal(124, "Youtube", R.drawable.youtube))
        list.add(Portal(125, "Yubico", R.drawable.yubico))
        list.add(Portal(126, "Ameren", R.mipmap.ic_ameren))
        list.add(Portal(127, "Computer", R.drawable.computer))
        list.add(Portal(128, "Pc", R.drawable.computer))
        list.add(Portal(129, "Microsoft", R.drawable.microsoft))
        list.add(Portal(130, "msn", R.drawable.msn))
        list.add(Portal(131, "Xfinity", R.drawable.xfinity))
        list.add(Portal(132, "Credit Karma", R.mipmap.credit_karma))
        list.add(Portal(133, "Adidas", R.drawable.ic_adidas))
        list.add(Portal(134, "Google Play", R.drawable.ic_google_play))
        list.add(Portal(135, "South India Bank", R.drawable.ic_south_indian_bank))
        list.add(Portal(136, "Admob", R.mipmap.ic_admob))
        list.add(Portal(137, "Adobe", R.mipmap.ic_adobe))
        list.add(Portal(138, "AIA SG", R.mipmap.ic_aia_sg))
        list.add(Portal(139, "Alaska Air", R.mipmap.ic_alaska_air))
        list.add(Portal(140, "AliExpress", R.mipmap.ic_aliexpress))
        list.add(Portal(141, "Asia Miles", R.mipmap.ic_asiamiles))
        list.add(Portal(142, "Best Buy", R.drawable.ic_best_buy))
        list.add(Portal(143, "UPI/BHIM", R.mipmap.ic_upi))
        list.add(Portal(144, "Capital One", R.mipmap.ic_capital_one))
        list.add(Portal(145, "Citi Bank", R.mipmap.ic_citi_bank))
        list.add(Portal(146, "City Of Lawrence", R.mipmap.ic_city_of_lawrence))
        list.add(Portal(147, "Coursera", R.mipmap.ic_coursera))


        return list
    }

    fun loadPortals(): HashMap<String, Int> {
        val portals = HashMap<String, Int>()
        portals["alipay"] = R.mipmap.ic_alipay
        portals["amazon"] = R.drawable.amazon
        portals["baidu"] = R.mipmap.ic_baidu
        portals["blogger"] = R.drawable.blogger
        portals["ebay"] = R.drawable.ebay
        portals["epfo"] = R.mipmap.ic_epfo
        portals["evernote"] = R.drawable.evernote
        portals["facebook"] = R.drawable.facebook
        portals["flipkart"] = R.mipmap.ic_flipkart
        portals["git"] = R.drawable.github
        portals["gmail"] = R.drawable.gmail
        portals["google"] = R.drawable.google
        portals["hdfc"] = R.mipmap.ic_hdfc_icon
        portals["icici"] = R.mipmap.ic_icici_bank
        portals["income tax"] = R.mipmap.ic_income_tax
        portals["instagram"] = R.drawable.instagram
        portals["kotak"] = R.mipmap.ic_kotak_bank
        portals["linkedIn"] = R.drawable.linkedin
        portals["netflix"] = R.mipmap.ic_netflix
        portals["nokri"] = R.mipmap.ic_nokri
        portals["ola"] = R.mipmap.ic_ola
        portals["oYO"] = R.mipmap.ic_oyo
        portals["payPal"] = R.drawable.paypal
        portals["paytm"] = R.mipmap.ic_paytm
        portals["pinterest"] = R.drawable.pinterest
        portals["quora"] = R.mipmap.ic_quora
        portals["reddit"] = R.mipmap.ic_reddit
        portals["sbi"] = R.mipmap.ic_sbi_bank
        portals["shopclues"] = R.mipmap.ic_shop_clues
        portals["skype"] = R.drawable.skype
        portals["snapdeal"] = R.mipmap.ic_snapdeal
        portals["spotify"] = R.drawable.spotify
        portals["tencent QQ"] = R.mipmap.ic_tencent_qq
        portals["twitter"] = R.drawable.twitter
        portals["uber"] = R.mipmap.ic_uber
        portals["yahoo"] = R.mipmap.ic_yahoo
        portals["whatsup"] = R.drawable.whatsapp
        portals["airbnb"] = R.drawable.airbnb
        portals["android"] = R.drawable.android
        portals["apple"] = R.drawable.apple
        portals["authy"] = R.drawable.authy
        portals["backbone"] = R.drawable.backbone
        portals["badoo"] = R.drawable.badoo
        portals["bing"] = R.drawable.bing
        portals["bitbucket"] = R.drawable.bitbucket
        portals["bitcoin"] = R.drawable.bitcoin
        portals["bluetooth"] = R.drawable.bluetooth
        portals["cloudFlare"] = R.drawable.cloudflare
        portals["codepen"] = R.drawable.codepen
        portals["delicious"] = R.drawable.delicious
        portals["digidentity"] = R.drawable.digidentity
        portals["digitalocean"] = R.drawable.digitalocean
        portals["discord"] = R.drawable.discord
        portals["disqus"] = R.drawable.disqus
        portals["docker"] = R.drawable.docker
        portals["dribbble"] = R.drawable.dribbble
        portals["dropbox"] = R.drawable.dropbox
        portals["duckduckgo"] = R.drawable.duckduckgo
        portals["flickr"] = R.drawable.flickr
        portals["ghost"] = R.drawable.ghost
        portals["gitlab"] = R.drawable.gitlab
        portals["go"] = R.drawable.go
        portals["google_play"] = R.drawable.google_play
        portals["google_plus"] = R.drawable.google_plus
        portals["hackernews"] = R.drawable.hackernews
        portals["heroku"] = R.drawable.heroku
        portals["html5"] = R.drawable.html5
        portals["ibm"] = R.drawable.ibm
        portals["intel"] = R.drawable.intel
        portals["keybase"] = R.drawable.keybase
        portals["kickstarter"] = R.drawable.kickstarter
        portals["ko_fi"] = R.drawable.ko_fi
        portals["laravel"] = R.drawable.laravel
        portals["lastpass"] = R.drawable.lastpass
        portals["line"] = R.drawable.line
        portals["linux"] = R.drawable.linux
        portals["lock"] = R.drawable.lock
        portals["mail"] = R.drawable.mail
        portals["mailchimp"] = R.drawable.mailchimp
        portals["mastodon"] = R.drawable.mastodon
        portals["medium"] = R.drawable.medium
        portals["meetup"] = R.drawable.meetup
        portals["nhs"] = R.drawable.nhs
        portals["npm"] = R.drawable.npm
        portals["opensource"] = R.drawable.opensource
        portals["patreon"] = R.drawable.patreon
        portals["pdf"] = R.drawable.pdf
        portals["phone"] = R.drawable.phone
        portals["plex"] = R.drawable.plex
        portals["raspberry_pi"] = R.drawable.raspberry_pi
        portals["rss"] = R.drawable.rss
        portals["samsunginternet"] = R.drawable.samsunginternet
        portals["sass"] = R.drawable.sass
        portals["slack"] = R.drawable.slack
        portals["slideshare"] = R.drawable.slideshare
        portals["snapchat"] = R.drawable.snapchat
        portals["soundcloud"] = R.drawable.soundcloud
        portals["spotify"] = R.drawable.spotify
        portals["stackoverflow"] = R.drawable.stackoverflow
        portals["steam"] = R.drawable.steam
        portals["strava"] = R.drawable.strava
        portals["symantec"] = R.drawable.symantec
        portals["telegram"] = R.drawable.telegram
        portals["tox"] = R.drawable.tox
        portals["trello"] = R.drawable.trello
        portals["tumblr"] = R.drawable.tumblr
        portals["twilio"] = R.drawable.twilio
        portals["ubuntu"] = R.drawable.ubuntu
        portals["unicode"] = R.drawable.unicode
        portals["upwork"] = R.drawable.upwork
        portals["vimeo"] = R.drawable.vimeo
        portals["vk"] = R.drawable.vk
        portals["w3c"] = R.drawable.w3c
        portals["wechat"] = R.drawable.wechat
        portals["wifi"] = R.drawable.wifi
        portals["wikipedia"] = R.drawable.wikipedia
        portals["windows"] = R.drawable.windows
        portals["wire"] = R.drawable.wire
        portals["wordpress"] = R.drawable.wordpress
        portals["workato"] = R.drawable.workato
        portals["yammer"] = R.drawable.yammer
        portals["yarn"] = R.drawable.yarn
        portals["yelp"] = R.drawable.yelp
        portals["youtube"] = R.drawable.youtube
        portals["yubico"] = R.drawable.yubico
        portals["Ameren"] = R.mipmap.ic_ameren
        portals["Computer"] = R.drawable.computer
        portals["pc"] = R.drawable.computer
        portals["microsoft"] = R.drawable.microsoft
        portals["msn"] = R.drawable.msn
        portals["xfinity"] = R.drawable.xfinity
        portals["Credit Karma"] = R.mipmap.credit_karma
        portals["Adidas"] = R.drawable.ic_adidas
        portals["Google Play"] = R.drawable.ic_google_play
        portals["South India Bank"] = R.drawable.ic_south_indian_bank
        portals["Admob"] = R.mipmap.ic_admob
        portals["Adobe"] = R.mipmap.ic_adobe
        portals["AIA SG"] = R.mipmap.ic_aia_sg
        portals["Alaska Air"] = R.mipmap.ic_alaska_air
        portals["AliExpress"] = R.mipmap.ic_aliexpress
        portals["Asia Miles"] = R.mipmap.ic_asiamiles
        portals["Best Buy"] = R.drawable.ic_best_buy
        portals["UPI/BHIM"] = R.mipmap.ic_upi
        portals["Capital One"] = R.mipmap.ic_capital_one
        portals["Citi Bank"] = R.mipmap.ic_citi_bank
        portals["City Of Lawrence"] = R.mipmap.ic_city_of_lawrence
        portals["Coursera"] = R.mipmap.ic_coursera
        return portals
    }


}