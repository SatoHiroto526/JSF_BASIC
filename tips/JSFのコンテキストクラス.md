# JSFのコンテキストクラス
## 以下クラスはCDI管理されているため@Inject可能
- FacesContext：JSFの実行パラメータなどに関する情報を扱うクラス
- ServletContext：サーブレット(サーバで動いているJava)に関する情報を扱うクラス
- ExternalContext：JSFのリクエストやセッションなど一般的な情報を扱うクラス
- HttpServletRequest：	現在のHTTPリクエストを扱うクラス