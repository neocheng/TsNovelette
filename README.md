# 📘 TsNovelette (星閱)

![App Icon Concept](https://img.shields.io/badge/Reading-Professional-gold)
![Platform](https://img.shields.io/badge/Platform-Android-green)
![Architecture](https://img.shields.io/badge/Architecture-Clean/MVI-blue)

**TsNovelette (星閱)** 是一款致力於提供「極致純淨」體驗的現代小說閱讀器。它能將網路上雜亂的小說網站轉化為如同電子書般的精美排版，並透過 AI 技術自動繞過各種技術壁壘。

## ✨ 功能亮點

- **🚀 極速優先搜尋**：並行檢索 10+ 個主流書庫，反應最快的站點結果優先置頂。
- **🛡️ 智慧破盾技術**：自動辨識並在背景解除 Cloudflare「5秒盾」防護，無感獲取內容。
- **🧹 手術級內容淨化**：自動移除 [相關作品]、廣告連結、Email、字母索引等網頁雜訊。
- **📍 像素級進度記憶**：精準紀錄閱讀章節與捲動位置，下次開啟自動還原到「那一行」。
- **🎨 個人化閱讀風格**：支援字體縮放、三種專業字型、以及包含「羊皮紙」與「深夜模式」在內的多種配色。
- **📱 全裝置最佳化**：完美適配手機與平板 (PAD)，提供自動調整的邊距與網格佈局。

## 🛠️ 技術棧

- **UI**: Jetpack Compose (100% Declarative)
- **Networking**: OkHttp + Jsoup (Advanced HTML Surgery)
- **Database**: Room (Novels, History, Favorites)
- **Storage**: Jetpack DataStore (Responsive Preferences)
- **Engine**: OpenCC4J (Real-time Simplified-Traditional Conversion)
- **DI**: Hilt / Dagger

## 📖 快速開始
1. 在搜尋框輸入小說名或作者（如「劍來」）。
2. 從搜尋結果中選擇一個來源進入目錄。
3. 點擊「繼續閱讀」或選擇章節，開始享受純淨閱讀。

---
*詳細技術細節請參閱 [TECHNICAL_DOC.md](./TECHNICAL_DOC.md)*
