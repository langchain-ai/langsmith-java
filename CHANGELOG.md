# Changelog

## [0.1.0-beta.33](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.32...v0.1.0-beta.33) (2026-12-30)


### Features

* **agent-auth:** issue agent access tokens for federated agents ([f32ff26](https://github.com/langchain-ai/langsmith-java/commit/f32ff261d314f241bb5667220e9c288bf6786662))
* **agentplatform:** add, list and remove federated logins on agent environments ([29eacac](https://github.com/langchain-ai/langsmith-java/commit/29eacacd193271e592e887d390b291cdd6aadf8e))
* **agentplatform:** recognise a federated caller as its agent at the gateways ([f32774c](https://github.com/langchain-ai/langsmith-java/commit/f32774c676646683258a4b30547704bbd36c66f8))
* **annotation-queues:** delete queue items by run ID ([e0f8625](https://github.com/langchain-ai/langsmith-java/commit/e0f8625466756fd29573dd1ebdbfbc86baf56427))
* **annotation-queues:** expose queue reviewers in the SDKs, CLI and MCP ([0ad6874](https://github.com/langchain-ai/langsmith-java/commit/0ad6874a1bd1c35a723731647b099c8280763e4c))
* **azure:** add the PROD and DEV tier to Azure data planes ([9e237be](https://github.com/langchain-ai/langsmith-java/commit/9e237bee0d64ef29631208c49ba537214115a56b))
* **azure:** make sandboxes opt-in on Azure BYOC data planes ([dfb834e](https://github.com/langchain-ai/langsmith-java/commit/dfb834e409d77e02c046f47634663848cbc60cc9))
* **byoc:** let GCP data planes name a customer image registry at creation ([093ac59](https://github.com/langchain-ai/langsmith-java/commit/093ac59d7c72eb9e807a4147f79efbb27123deee))
* **byoc:** report whether a workspace's data plane serves the frontend ([7c960b6](https://github.com/langchain-ai/langsmith-java/commit/7c960b63053cdad3062fcee2390017d51431e548))
* chart thread evaluator feedback on coding agent overviews ([e53a6ff](https://github.com/langchain-ai/langsmith-java/commit/e53a6ff2fc449f2075dcf93bf6731cee76967b76))
* **cli:** add projects update-v2 and deprecate projects update ([4e805eb](https://github.com/langchain-ai/langsmith-java/commit/4e805eb4101b6f6fa7ea4662c6221913fb29e8e1))
* **cli:** expose audit logs in the SDKs, CLI and MCP catalog ([28a420f](https://github.com/langchain-ai/langsmith-java/commit/28a420f4ce68c7d660dc30cae8ba0695dfb5e45a))
* **cli:** expose dataset versions in the SDKs, CLI and MCP catalog ([9643738](https://github.com/langchain-ai/langsmith-java/commit/9643738f35a01e0f7246d4f767d0eecba4744997))
* **cli:** expose run rule create as evaluators create-rule ([c2b17e0](https://github.com/langchain-ai/langsmith-java/commit/c2b17e03bafc69fcf08c46080b5b67abd6bd09a9))
* **cli:** expose the runs users query in the SDKs, CLI and MCP catalog ([5127cfb](https://github.com/langchain-ai/langsmith-java/commit/5127cfbd7bcafbe9dd5ee5cddeb168bed35cc023))
* **datasets:** publish example_filter in the API docs, SDKs and /info ([5f90227](https://github.com/langchain-ai/langsmith-java/commit/5f902274a03f66c38838de769dd0908da327ce52))
* **deprecation:** require a migration guide link on every new deprecation ([10072e4](https://github.com/langchain-ai/langsmith-java/commit/10072e4b5a65c14b153719f2edcd560530829893))
* **fleet:** return each agent's tracing project from the Fleet agents API ([19125fc](https://github.com/langchain-ai/langsmith-java/commit/19125fc0847016d2c5c7cd8f8ac0db4331d4297c))
* **fleet:** show agents shared across workspaces ([7ee2b39](https://github.com/langchain-ai/langsmith-java/commit/7ee2b3934d8ce14bd8a81ba031662c91da445f50))
* **mda:** use Agent Auth for Studio GitHub setup behind feature flag ([04cf036](https://github.com/langchain-ai/langsmith-java/commit/04cf036f9631d796a40b4012df8b1413f9472250))
* **redaction:** persist project redaction settings and ignore rule paths ([c1d88ec](https://github.com/langchain-ai/langsmith-java/commit/c1d88ec772753fe6f8a3cf4dc1944addb466b5cc))
* **sandbox-deployments:** share one sandbox per environment and run task tools on the platform ([1752736](https://github.com/langchain-ai/langsmith-java/commit/1752736f0bf2ca0ccbfce1540c3c0706feb9833f))
* **sandboxes:** 7-day sandbox memory lifetime, enforced per workspace by flag, warn-only by default ([7c46e6f](https://github.com/langchain-ai/langsmith-java/commit/7c46e6f4d0ec61b6ee1125701e1768670e7c35a5))
* **sandboxes:** add detached command start with keep-alive and signed exit webhooks ([a18f151](https://github.com/langchain-ai/langsmith-java/commit/a18f151acb125a108d750b1b2e409761e741f0eb))
* **sandboxes:** run a startup command on every boot without memory ([63f9cad](https://github.com/langchain-ai/langsmith-java/commit/63f9cad09b546f0315205c5085797de85896b38d))
* **sandboxes:** serve download links from a stored copy behind a 16-character token ([c114613](https://github.com/langchain-ai/langsmith-java/commit/c114613d29df64781f289cf2d4abbc4fd11b38c3))
* **sandboxes:** stdin, kill and kill_on_disconnect on the exec SSE stream; client.sandboxes streams over SSE only ([d71fdc5](https://github.com/langchain-ai/langsmith-java/commit/d71fdc5ad962d874cc236f179745feb0ce796ded))
* **sandboxes:** support shared RWX mounts for CladeFS volumes ([7c5bc6e](https://github.com/langchain-ai/langsmith-java/commit/7c5bc6efba78f97fc99b9ac6cab4bce2cf153fd9))
* **saved-views:** add a cursor-paginated v2 list of a project's saved views ([9f46889](https://github.com/langchain-ai/langsmith-java/commit/9f46889dd3092b5b007d89ce50ec5b5f213ac00b))
* show elapsed duration in the Threads table ([e56d449](https://github.com/langchain-ai/langsmith-java/commit/e56d449dfbce87b8a52be914222dbe70bce06a59))
* **tracing:** expose custom views in the CLI ([b36d1c0](https://github.com/langchain-ai/langsmith-java/commit/b36d1c0c51a70df6bd12f0e6ad668b38357f3611))


### Bug Fixes

* **agent-auth:** keep connect links right when a principal has several accounts ([bd899e7](https://github.com/langchain-ai/langsmith-java/commit/bd899e79ed7c3d223788fff7e2adae0e97d5bc97))
* **feedback:** keep presigned feedback tokens working after the run leaves Redis ([28f979d](https://github.com/langchain-ai/langsmith-java/commit/28f979d70c8e80dd8356e96ed139ef27c46184a1))
* **fleet:** enforce ownership, inventory, and grant cleanup boundaries ([5f3590f](https://github.com/langchain-ai/langsmith-java/commit/5f3590fa5b7e15aeb2e9642037011cd3e165d478))
* **gateway:** block workspace secrets sent outside their allowed hosts by default ([f873cda](https://github.com/langchain-ai/langsmith-java/commit/f873cda6cbc0f2edc18f6129905eaf659966d265))


### Chores

* **deps:** bump the minor-and-patch group across 1 directory with 5 updates ([e3792b1](https://github.com/langchain-ai/langsmith-java/commit/e3792b11acd7d53ae2093e92cf9349a29b3901a2))
* **java:** bump Tomcat embed constraints in example to 11.0.29 ([aefd5d0](https://github.com/langchain-ai/langsmith-java/commit/aefd5d076c8a9a7622f237b6eeed1c400980f32e))


### Documentation

* **runs:** document v2 runs query time bounds and 401-day limit ([efcad7b](https://github.com/langchain-ai/langsmith-java/commit/efcad7b88ab97477a9e254ad8edbdd4c578ffb3e))
* **sandboxes:** backtick placeholder URLs in API field descriptions ([6e229b3](https://github.com/langchain-ai/langsmith-java/commit/6e229b36ad4d0d276183b1eae98a1ee007e00c45))
* use v2 filters in query API references ([4369b4e](https://github.com/langchain-ai/langsmith-java/commit/4369b4e773071af5abd53cb52070146246fc6c73))

## [0.1.0-beta.32](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.31...v0.1.0-beta.32) (2026-12-16)


### ⚠ BREAKING CHANGES

* **annotation-queues:** items.list returns ItemsBidirectionalCursorGetPagination instead of ItemsCursorGetPagination in Python, TypeScript and Go
* **runs:** cursor-paginate GET /v2/traces/{trace_id}/runs [closes LSO-5055]

### Features

* add cursor-paginated workspaces listing ([be576fd](https://github.com/langchain-ai/langsmith-java/commit/be576fd64c65138fff2cff62398befe7f0866f53))
* **annotation-queues:** expose previous_cursor on items.list pages ([a875368](https://github.com/langchain-ai/langsmith-java/commit/a875368de9c287e87dc2ea026277bf794b2203b3))
* **annotation-queues:** items.list returns ItemsBidirectionalCursorGetPagination instead of ItemsCursorGetPagination in Python, TypeScript and Go ([a875368](https://github.com/langchain-ai/langsmith-java/commit/a875368de9c287e87dc2ea026277bf794b2203b3))
* **annotation-queues:** let backward item lists start from the end ([619f78e](https://github.com/langchain-ai/langsmith-java/commit/619f78ebd5e581b6f510c16c2632073dcf95888d))
* **byoc:** accept a custom hostname for Azure data planes ([5255013](https://github.com/langchain-ai/langsmith-java/commit/52550132922263794903219dfc74e8e39e84e006))
* **byoc:** serve GCP data planes at a customer hostname ([d792171](https://github.com/langchain-ai/langsmith-java/commit/d792171de7b40c3fd2887cc401e5ddfd69f0616d))
* **byoc:** set an AWS custom domain on data plane creation ([766964a](https://github.com/langchain-ai/langsmith-java/commit/766964a1201e41cab4c73e6b8c7d67e42e6e0dbe))
* **byoc:** show GCP custom domain DNS records in the API and UI ([9b538e5](https://github.com/langchain-ai/langsmith-java/commit/9b538e5384ef105e9a25b0588bbb9b55502bedf6))
* **charts:** record and show dashboard creators ([849f426](https://github.com/langchain-ai/langsmith-java/commit/849f42627e7f212b5c8994855fedf0937df1ceca))
* **cli:** expose organization model prices in the SDKs, CLI and MCP catalog ([167c69e](https://github.com/langchain-ai/langsmith-java/commit/167c69ec0da30906aa14bbc384e4edb8dee9feb5))
* **cli:** expose project end users in the SDKs, CLI and MCP catalog ([8c909f3](https://github.com/langchain-ai/langsmith-java/commit/8c909f357b8db9c89622f15c2922770128b28a71))
* **cli:** expose prompt repos and commits in the CLI and MCP catalog ([31202bc](https://github.com/langchain-ai/langsmith-java/commit/31202bce1d7ca87e8a95f7db3336d15ad8439864))
* **cli:** expose user groups in the SDKs, CLI and MCP catalog ([05dfaaa](https://github.com/langchain-ai/langsmith-java/commit/05dfaaa9c8d3a1e512d97fadb4d4a16a4dd40f80))
* **data-planes:** let BYOC customers set the sandbox host pool size on AWS ([27ba1a8](https://github.com/langchain-ai/langsmith-java/commit/27ba1a82b65a486ac856fc5b58c3c22dfa8722dd))
* **evaluators:** create raven-1 trajectory model evaluators in one API call ([e6f4dd9](https://github.com/langchain-ai/langsmith-java/commit/e6f4dd9ca3f134ff2eb804b5c5fccdd0874c9c36))
* **fleet:** publish agent and thread operations and generate them in the SDKs ([4a62e02](https://github.com/langchain-ai/langsmith-java/commit/4a62e02dbc71e80acf264e3dbc2667349e61c644))
* record which rule added each annotation queue item ([18694fe](https://github.com/langchain-ai/langsmith-java/commit/18694feb574a3bdbb0a8567bd6f971b8f448cc15))
* **run-rules:** turn off rules whose saved filter SmithDB rejects [closes LSO-5316] ([8bef484](https://github.com/langchain-ai/langsmith-java/commit/8bef48490b0effa7ba8378d6e66b87dda6a18114))
* **runs:** cursor-paginate GET /v2/traces/{trace_id}/runs [closes LSO-5055] ([8266a5c](https://github.com/langchain-ai/langsmith-java/commit/8266a5caf882bb3d4923592fabafe7c9ffc8b0ed))
* **sandboxes:** configurable refresh interval for bucket mounts ([836ec5b](https://github.com/langchain-ai/langsmith-java/commit/836ec5b35c8b648a9f157e3b047e622af1669beb))
* **sandboxes:** support regional endpoints for GCS mounts ([9eecad8](https://github.com/langchain-ai/langsmith-java/commit/9eecad8263d7bd56d6636dd880d37c0c31e36ed7))
* **sessions:** add Go v2 project delete routes ([7c71c89](https://github.com/langchain-ai/langsmith-java/commit/7c71c89f138f2c9b41aada69a3550bb7029553f0))
* **smithdb:** support PostgreSQL extended queries in the gateway ([3276b4f](https://github.com/langchain-ai/langsmith-java/commit/3276b4fd02852e0fa8aa4984d9eaaf594dcb9871))


### Documentation

* **sql:** describe the SQL dialect for query_sql and sql query ([894ea56](https://github.com/langchain-ai/langsmith-java/commit/894ea5679dbbb23fe4cb48b00403927754c15273))


### Build System

* **deps:** bump the minor-and-patch group across 1 directory with 3 updates ([6cbf7f4](https://github.com/langchain-ai/langsmith-java/commit/6cbf7f48a49182867c4003fb356b1f41a24a4b10))

## [0.1.0-beta.31](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.30...v0.1.0-beta.31) (2026-12-07)


### Features

* add Azure OpenAI as a decision-model provider ([803a401](https://github.com/langchain-ai/langsmith-java/commit/803a401259a185860d2a156d446bbb27cf2956df))
* **annotation-queues:** record finals as feedback on the item's run ([e3cd810](https://github.com/langchain-ai/langsmith-java/commit/e3cd810fac84ec19f0faa47182aaefa71f545eb9))
* **annotation-queues:** separate Disagreed from Completed in the review sidebar and queue Overview ([5d6218f](https://github.com/langchain-ai/langsmith-java/commit/5d6218fac4a05527e09ca66c44e9e6553507eb0c))
* **authz:** switch checks to the renamed permissions [resolves ENT-2053] ([d03cd98](https://github.com/langchain-ai/langsmith-java/commit/d03cd9811f2045a875789b978bc2fc6ca2190c4f))
* **deprecation:** move the v1 SaaS sunset to Feb 15, 2027 ([38a027b](https://github.com/langchain-ai/langsmith-java/commit/38a027bc58a915d3969855bbb465dec25c1b5602))
* **mcp:** let agents set up online evaluation and automation rules ([beffd52](https://github.com/langchain-ai/langsmith-java/commit/beffd52cd388e5e8f8a713355895bd96a6afcb4e))
* **sandboxes:** publish the sandbox architecture field ([f68063d](https://github.com/langchain-ai/langsmith-java/commit/f68063d644a1d87f374c855c1acfb934605ccd90))
* **sql:** stream SQL query results on request ([dc5480d](https://github.com/langchain-ai/langsmith-java/commit/dc5480d3efb77074b6f2e3c4fa24a993f1fde9a8))


### Bug Fixes

* **annotation-queues:** restore legacy single-review completion for service accounts ([c814481](https://github.com/langchain-ai/langsmith-java/commit/c814481749d04130ecbd76b3957a25af823a9953))
* **sdk:** don't retry datasets clone ([2717dc9](https://github.com/langchain-ai/langsmith-java/commit/2717dc91be2b4a6f56a7a98bbdcb91a61e925ed2))


### Chores

* **deps:** bump the minor-and-patch group across 1 directory with 3 updates ([509fc9c](https://github.com/langchain-ai/langsmith-java/commit/509fc9cc2068b0457eb032a672c8e23aafd93bba))


### Documentation

* document v2 query filter syntax ([391bc75](https://github.com/langchain-ai/langsmith-java/commit/391bc7567a882b81af24a70cc163ae6dc65a1480))

## [0.1.0-beta.30](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.29...v0.1.0-beta.30) (2026-12-02)


### ⚠ BREAKING CHANGES

* add cursor-paginated workspace secrets listing

### Features

* accept cancelled run status in readers ([77100c1](https://github.com/langchain-ai/langsmith-java/commit/77100c117124e60fbe268ecf68c2bff8898f146b))
* add cursor-paginated workspace secrets listing ([5d469fc](https://github.com/langchain-ai/langsmith-java/commit/5d469fc8c758e74b7c8c859e9be1eb12625565a8))
* **annotation-queues:** add open and waiting_on_others item lists ([e307f9a](https://github.com/langchain-ai/langsmith-java/commit/e307f9a6547657c3ac1e567edb746319d6b54870))
* **annotation-queues:** list a queue's reviewers with their progress ([7e434f5](https://github.com/langchain-ai/langsmith-java/commit/7e434f5e17fb4899e05569f925118d295f051637))
* **annotation-queues:** return agreement on the items list and count ([1dde4bd](https://github.com/langchain-ai/langsmith-java/commit/1dde4bdf42862cc2b369172181ef2903904c89b0))
* **annotation-queues:** set and clear a final answer on a completed item ([1731761](https://github.com/langchain-ai/langsmith-java/commit/173176170ddf4ff417bcd4c37613b59f78a5a62f))
* **cli:** expose sandbox memory, lifecycle, snapshot, volume and file options ([72d3bf6](https://github.com/langchain-ai/langsmith-java/commit/72d3bf6696ab724a923e2aebbb394295d1f93d95))
* Context Hub stores binary and large files, and Git mirrors ([8bb9e79](https://github.com/langchain-ai/langsmith-java/commit/8bb9e795c29e4657b5e1fb728ab2e85914fbbaf1))
* **evaluators:** add a trajectory evaluator type for raven-1 ([015ef8c](https://github.com/langchain-ai/langsmith-java/commit/015ef8cf92b9e2fa94595ac503c300b32a301c44))
* **feedback:** delete feedback from Go ([9d8d872](https://github.com/langchain-ai/langsmith-java/commit/9d8d8721ea52e22ec8af079c59ffc41fe154ef21))
* **host:** chart Postgres out-of-memory restarts for Cloud SQL deployments ([edcbad5](https://github.com/langchain-ai/langsmith-java/commit/edcbad506165071478c34a34f745c26b4d9bdf1b))
* let LangSmith MCP agents report product feedback ([573cbae](https://github.com/langchain-ai/langsmith-java/commit/573cbae57409a5a35ebf192ee2c39887513d1f51))
* **runs:** add stride to /v2/threads/stats and return thread feedback stats ([60826e9](https://github.com/langchain-ai/langsmith-java/commit/60826e93e34d58e5927817dee01a2b084c449b36))
* **runs:** expose inserted_at on V2 run and comparison reads ([b632af2](https://github.com/langchain-ai/langsmith-java/commit/b632af214e04d08b016517f8d44944bb1d295453))
* **sandboxes:** publish command and network log OpenAPI contracts ([e097510](https://github.com/langchain-ai/langsmith-java/commit/e097510cfe44812a75b4abe73d76006df8417ed1))
* **sdk:** add sandbox volumes, batch delete and usage to the SDKs ([2e1ce77](https://github.com/langchain-ai/langsmith-java/commit/2e1ce771cf1b84b94723d3d59773b1f3bebfd7a0))
* **sdk:** generate organization data planes ([dd2120f](https://github.com/langchain-ai/langsmith-java/commit/dd2120f5df9f78ba1f7b1d36693ad43e772438fe))
* **sdk:** generate workspace resource tag keys and values ([6efbfea](https://github.com/langchain-ai/langsmith-java/commit/6efbfea8e36c73b9ca25134dc28860792b105b3f))


### Bug Fixes

* gate sandbox nested virtualization behind an entitlement ([005ccc1](https://github.com/langchain-ai/langsmith-java/commit/005ccc1f7522d191101cb2b63213e30c524cee59))
* **run-rules:** apply all filters together in GET /runs/rules ([47bee82](https://github.com/langchain-ai/langsmith-java/commit/47bee82c3fdc522bad76978a5ce867ae61cc6b81))
* **run-rules:** return backfill_id on create and list every outcomes page in backfill logs ([ece1034](https://github.com/langchain-ai/langsmith-java/commit/ece10343cb34a9eb6b6c3b9b4deab1fee710a0f9))
* **runs:** gate standard runs/query page limits behind FF_RUNS_QUERY_PAGE_LIMITS [closes LSO-5052] ([67f4378](https://github.com/langchain-ai/langsmith-java/commit/67f4378320da0dbc33c651d894313c0a81e8cc16))
* **runs:** name the /runs/stats response and gate problem-details 422s [closes LSO-5054] ([ca1eb90](https://github.com/langchain-ai/langsmith-java/commit/ca1eb90b3c80e1b7a3d9e26eac3a07df56695cec))
* **sdks:** patch vulnerable Java, JavaScript and Python SDK dependencies ([792557c](https://github.com/langchain-ai/langsmith-java/commit/792557c0847204fc18319bf9415066e71638df9f))


### Reverts

* restore CodeQL workflow ([#255](https://github.com/langchain-ai/langsmith-java/issues/255)) ([2c09882](https://github.com/langchain-ai/langsmith-java/commit/2c098820f08a856172e6602956beccc08a5152db))


### Chores

* **java:** force guava 33.7.2-jre on formatter classpaths ([32d499c](https://github.com/langchain-ai/langsmith-java/commit/32d499cd41d4a350c0d5f02066cf97f05063a3a1))


### Documentation

* **runs:** mark POST /v2/traces/query as a read [closes LSO-5053] ([7e4b5da](https://github.com/langchain-ai/langsmith-java/commit/7e4b5daf6e9a52bcb3b0ec842a75ff31c29d3548))


### Build System

* **java:** patch JSON-java on the ProGuard build classpath ([9f815b5](https://github.com/langchain-ai/langsmith-java/commit/9f815b571e5dea7eb4409d2ba8be10ee87fbd053))

## [0.1.0-beta.29](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.28...v0.1.0-beta.29) (2026-11-17)


### ⚠ BREAKING CHANGES

* **api:** return the full workspace from create and rename
* **sessions:** publish v2 write APIs and SDK methods
* **sandboxes:** require explicit permissions for sandbox access delegation
* **sandboxes:** add literal and callback proxy attribution
* **api:** document commit manifest_sha as base64 and require manifest on create
* **sessions:** filter GET /api/v2/sessions by session type
* **api:** hide the Missing sentinel from annotation queue and chart PATCH schemas
* **sessions:** document project costs as numbers

### Features

* add evaluator metadata field ([1d9edcd](https://github.com/langchain-ai/langsmith-java/commit/1d9edcdd125605e70d51d9592c86eca29f7d5116))
* add HTTPS destination rewrite rules for sandboxes ([56c772d](https://github.com/langchain-ai/langsmith-java/commit/56c772d3b479b019be9de323a83f8c91200d9011))
* **agent-platform:** expose the agent's UUID on agent responses ([c3170f5](https://github.com/langchain-ai/langsmith-java/commit/c3170f5df215e61c564c056182d233d79911f68b))
* **annotation-queues:** return rubric keys from the queue list behind include_rubric_keys ([5a96eb8](https://github.com/langchain-ai/langsmith-java/commit/5a96eb85b225c6965928e012c45b6f68134a21fb))
* **annotation-queues:** rubric item required_if and visible_if conditions ([233102f](https://github.com/langchain-ai/langsmith-java/commit/233102f3e8257e53030601901836bde6562ad67d))
* **cli,sdk-go:** store profile secrets in the OS keychain ([15c58c9](https://github.com/langchain-ai/langsmith-java/commit/15c58c99be0148ee69cfd56a8012b2ee594345e2))
* **cli:** add langsmith evaluators create-decision-model ([f9421c9](https://github.com/langchain-ai/langsmith-java/commit/f9421c989fb6b89aafdb7c7b77684b2f70e47481))
* **cli:** expose feedback list and create ([b3cdec9](https://github.com/langchain-ai/langsmith-java/commit/b3cdec9bac21f0b1d08b334e440e198702dc7110))
* **commits:** add cursor pagination to commits list ([1ad8b96](https://github.com/langchain-ai/langsmith-java/commit/1ad8b960a9201ed8fde651f27e82645507a677df))
* **datasets:** deprecate PUT /datasets/{dataset_id}/splits ([5fbebc7](https://github.com/langchain-ai/langsmith-java/commit/5fbebc771e3021b63e34086bee90b2ab9584b491))
* **engine:** add issue type (actionable | finding) ([5fb1dc7](https://github.com/langchain-ai/langsmith-java/commit/5fb1dc7b04ed69c60982f6e50b7e2eed2652ec6d))
* expose AI search parse in the public API and SDKs ([c724e15](https://github.com/langchain-ai/langsmith-java/commit/c724e151801cc354ce8c40df812e8f6ecdb7cbe0))
* **feedback:** add allows_multiple_categories flag to categorical feedback configs ([496db09](https://github.com/langchain-ai/langsmith-java/commit/496db09d9b099d52de6f47116b2a1fd9af52fd51))
* filter evaluators by metadata ([0ce43e8](https://github.com/langchain-ai/langsmith-java/commit/0ce43e843fe7855f1a9aeb94ddf02d1e6cfd94fe))
* generate SQL query SDK clients ([a016cb8](https://github.com/langchain-ai/langsmith-java/commit/a016cb89cfac07d5fa1b452aee8bcc3fcce0d55c))
* **hub:** add cursor pagination to GET /api/v1/repos ([b4475b0](https://github.com/langchain-ai/langsmith-java/commit/b4475b0a28f92d4a7e5424de69f2b92586074789))
* parse AI search in query endpoints ([629a3a9](https://github.com/langchain-ai/langsmith-java/commit/629a3a9c556f26f5c35e5ccf0452eecb66949710))
* per-priority queue charts on the deployment metrics page ([eba6c3d](https://github.com/langchain-ai/langsmith-java/commit/eba6c3d1f5fab05e812bbe50a7a70734163f76d9))
* **rules:** deprecate GET /api/v1/runs/rules and index run_rules for V2 paging ([4451b13](https://github.com/langchain-ai/langsmith-java/commit/4451b13c6280c8e75f0e9a31496b0e862faeead0))
* **run-rules:** accept v2 filters for thread evaluators ([3d6ba88](https://github.com/langchain-ai/langsmith-java/commit/3d6ba8861628a79e2494df7120caccb602a7732a))
* **run-rules:** thread-level decision-model rules ([5462f26](https://github.com/langchain-ai/langsmith-java/commit/5462f26a8617b9db17982cdf87178bd15c958e1d))
* **sandboxes:** add literal and callback proxy attribution ([ab95338](https://github.com/langchain-ai/langsmith-java/commit/ab9533837739cdae487cac3c878fc52b3024170a))
* **sandboxes:** allow non-persistent mode for all tenants ([9282338](https://github.com/langchain-ai/langsmith-java/commit/9282338162edff2a79306e4e311232c64fc250e0))
* **sandboxes:** AWS session tags on proxy role rules ([4c63ea8](https://github.com/langchain-ai/langsmith-java/commit/4c63ea8e2e4711c3902f2ef29bbeb0f6a514cf07))
* **sandboxes:** narrow AWS/GCP proxy rules with match_hosts, pass through presigned URLs ([d16d353](https://github.com/langchain-ai/langsmith-java/commit/d16d353ffd4aae0dbef6f2fc1a51bca1cea086fa))
* **sandboxes:** require explicit permissions for sandbox access delegation ([7706c9e](https://github.com/langchain-ai/langsmith-java/commit/7706c9e807631eaadd31b7d5fed38ffe3cb84da0))
* **sandboxes:** restrict header rules to an exact scheme and port ([14d04d4](https://github.com/langchain-ai/langsmith-java/commit/14d04d41a54985362c3da603536d4b1fec8e7f28))
* **sandboxes:** show granular usage instead of dollar estimates ([4446bf5](https://github.com/langchain-ai/langsmith-java/commit/4446bf59cdb5a0a79ba0a47b9e9c1af52402fa27))
* scope roster queue review to dealt assignments ([dde889d](https://github.com/langchain-ai/langsmith-java/commit/dde889d27bdcae35275691a7302d94f305f5667d))
* **sdk:** add bulk example metadata update to the SDKs ([42a819d](https://github.com/langchain-ai/langsmith-java/commit/42a819d903a0b13326202af9d5a3f33cb0b277e6))
* **sdk:** add datasets.listV2 for GET /api/v2/datasets ([405ab37](https://github.com/langchain-ai/langsmith-java/commit/405ab371d755af8527576cc6a0ae9e2e394ff7bd))
* **sdk:** generate workspace secrets list ([1d8ac26](https://github.com/langchain-ai/langsmith-java/commit/1d8ac26a57f571db4b3c9348bed3339207726f25))
* **sdk:** read profile api_key_env in Python, JS and Java SDKs ([a331bb3](https://github.com/langchain-ai/langsmith-java/commit/a331bb3f2debe4d083aa2fa3806cec1db1b900d1))
* **sdks:** add create_decision_model to the generated SDKs ([a1acc44](https://github.com/langchain-ai/langsmith-java/commit/a1acc449313c7602bd5c43f4456fcd1776a7e3a2))
* **sdks:** add paginated V2 rule-list methods ([0a9cb60](https://github.com/langchain-ai/langsmith-java/commit/0a9cb609ef49b45146f381d9c01750f68c61a2aa))
* **sdks:** move internal methods off deprecated endpoints ([69d552b](https://github.com/langchain-ai/langsmith-java/commit/69d552bc787c0ddf687f4e42f5d62ccda44b0e3c))
* search agents by normalized name or ID ([5bbccbb](https://github.com/langchain-ai/langsmith-java/commit/5bbccbb4bfc286fc8e6f68d47552deb416e96e3e))
* **sessions:** accept longlived_ttl_days on POST and PATCH /sessions ([9644a11](https://github.com/langchain-ai/langsmith-java/commit/9644a11105b45555c29063f7ce9a8ebbad38918e))
* **sessions:** add cursor-paginated GET /api/v2/sessions ([823124d](https://github.com/langchain-ai/langsmith-java/commit/823124d9b586d94cedd42c6aef6a128efad7cc59))
* **sessions:** filter GET /api/v2/sessions by session type ([32668af](https://github.com/langchain-ai/langsmith-java/commit/32668affc4ee41efb3eb7d8505b9d0033fd2c518))
* **sessions:** publish v2 write APIs and SDK methods ([038b784](https://github.com/langchain-ai/langsmith-java/commit/038b7847a5ba4976f3f12b4fa78a2617dea5242a))
* show dataplane name in workspace selector ([e3406e1](https://github.com/langchain-ai/langsmith-java/commit/e3406e121e746c591e8a5188447f8ca31c9d3522))
* show total agent count in the table header ([9c0b815](https://github.com/langchain-ai/langsmith-java/commit/9c0b81534877e0880a258823c0aa2b50839532aa))
* **ttl:** make the allowed long-lived retention days configurable ([3a74757](https://github.com/langchain-ai/langsmith-java/commit/3a74757135dcb75b46e61f70f47ddfd27a3c95ac))


### Bug Fixes

* **api:** document commit manifest_sha as base64 and require manifest on create ([2e413c7](https://github.com/langchain-ai/langsmith-java/commit/2e413c7f80cfe2fb6d5245d7aa77c8e2d23db738))
* **api:** hide the Missing sentinel from annotation queue and chart PATCH schemas ([86ba932](https://github.com/langchain-ai/langsmith-java/commit/86ba932f58f25579defda2a9f15c98f36ef1daab))
* **api:** return the canonical workspace model from GET /api/v1/settings ([d067e8e](https://github.com/langchain-ai/langsmith-java/commit/d067e8e507d08bec91e2fca84cbaf024cb06f2ce))
* **api:** return the full workspace from create and rename ([9dd8316](https://github.com/langchain-ai/langsmith-java/commit/9dd83167376348c0bab7021977e4f71672d46471))
* enable changing Studio no-code agent owners ([c8e2e19](https://github.com/langchain-ai/langsmith-java/commit/c8e2e198a0ac4f285ddf5ceab3c8421660bbcece))
* **evaluators:** show the effective spend limit in the evaluator tables ([f3ab49b](https://github.com/langchain-ai/langsmith-java/commit/f3ab49b5dcebe2ef4ea3e7da5589f78c999d2653))
* expose session dashboards in Python and TypeScript SDKs ([15984f4](https://github.com/langchain-ai/langsmith-java/commit/15984f4308fcc7fc49be6242eb20d2733bc9d172))
* **hub:** return the canonical repo model from PATCH /api/v1/repos ([faf84e4](https://github.com/langchain-ai/langsmith-java/commit/faf84e4278848e13cb9b118e3c74ea4af0a68bbd))
* **sandboxes:** cap non-persistent sandbox disk at 16 GiB per vCPU ([d048411](https://github.com/langchain-ai/langsmith-java/commit/d048411c10df551bf3bbad507040c878f19a7ef2))
* **sandboxes:** never attach proxy credentials to non-canonical paths ([c1c3a90](https://github.com/langchain-ai/langsmith-java/commit/c1c3a9008af05725662786c36cb629b732f5ffb4))
* **sandboxes:** retain recorded storage across sampling gaps ([152379b](https://github.com/langchain-ai/langsmith-java/commit/152379b488155cb26d8125e902c0e1206e0b2407))
* **sdks:** unify shared-profile OAuth refresh locking ([90cf3d2](https://github.com/langchain-ai/langsmith-java/commit/90cf3d27f0b0bf2e24d6bedcce74d6815413a761))
* **sessions:** align v1 endpoint sunset notices to July 1, 2027 ([3b07a48](https://github.com/langchain-ai/langsmith-java/commit/3b07a48d93faddc1213e4a9faf594ba613a77a5d))
* **sessions:** document project costs as numbers ([b8fe56f](https://github.com/langchain-ai/langsmith-java/commit/b8fe56fb5d6169469d3bedbd8e52315e08add93e))


### Chores

* **deps:** bump the minor-and-patch group across 1 directory with 4 updates ([367edf5](https://github.com/langchain-ai/langsmith-java/commit/367edf5fedd466205046fa87c955128a61559e86))
* **deps:** bump the minor-and-patch group across 1 directory with 8 updates ([5bac834](https://github.com/langchain-ai/langsmith-java/commit/5bac834cc75f8a062d9c40d4a3a12c10b85296ef))
* **deps:** bump the minor-and-patch group in /sdks/java with 4 updates ([cec7d5f](https://github.com/langchain-ai/langsmith-java/commit/cec7d5f680f30460afccfba77515a2b5b28191bf))
* **java:** bump guava test pin to 33.7.2-jre for security fix ([7d1c187](https://github.com/langchain-ai/langsmith-java/commit/7d1c1871f1bea59f51977269a2cdeeddf3268b8f))


### Documentation

* **annotation-queues:** document extend_trace_retention default on add items ([4087916](https://github.com/langchain-ai/langsmith-java/commit/40879162dd971c1922cb582531bffda7b65362b6))
* **api:** describe the annotation queue, example and feedback token CLI flags ([a948176](https://github.com/langchain-ai/langsmith-java/commit/a94817681b2deee63a4729dec3d4e57c48ea17f4))
* clarify public trace query read semantics ([c0496cb](https://github.com/langchain-ai/langsmith-java/commit/c0496cbb876222ced0c8268d4c2dbcf677e1fddd))
* **sandboxes:** document match_paths on proxy rules ([83d876c](https://github.com/langchain-ai/langsmith-java/commit/83d876cb7bf73f0c30bf6f4620458165cbae4662))


### Build System

* refresh CA bundles for dev ops ([67df18c](https://github.com/langchain-ai/langsmith-java/commit/67df18c23be8b6a5c5012dd97ca82c18d2847411))

## [0.1.0-beta.28](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.27...v0.1.0-beta.28) (2026-10-27)


### ⚠ BREAKING CHANGES

* **sandboxes:** add sandbox volumes

### Features

* add agent owner API support ([415e006](https://github.com/langchain-ai/langsmith-java/commit/415e006cb2291bf50f63029de075a071c66bb2ea))
* **agents:** add agent registry CRUD to SDKs and CLI ([5c64566](https://github.com/langchain-ai/langsmith-java/commit/5c645660a1c96d5dcf8449b5bb091a2611134432))
* allow listing examples without default fields ([9150a75](https://github.com/langchain-ai/langsmith-java/commit/9150a7546e31fc0ecdb1487cafed1f5fce36d36a))
* **backend:** add support for uploading custom avatars for agents ([f8ee663](https://github.com/langchain-ai/langsmith-java/commit/f8ee6633668bc125e7ebeda43c827ff35fad7b98))
* **cli:** expose datasets clone to the CLI ([7735519](https://github.com/langchain-ai/langsmith-java/commit/7735519e1688ea70f68693eb336f006b23531234))
* **cli:** expose datasets share to the CLI ([5a9527b](https://github.com/langchain-ai/langsmith-java/commit/5a9527ba04a6f5933b618feac7a41d429ec75ef3))
* **cli:** expose datasets splits to the CLI ([0ad4163](https://github.com/langchain-ai/langsmith-java/commit/0ad41636d6a824f4584b8f44d2840a901662642b))
* **cli:** expose datasets update to the CLI ([bef4f31](https://github.com/langchain-ai/langsmith-java/commit/bef4f315af1bce800afe881575a02ebd5c2ed741))
* **cli:** expose datasets update-tags to the CLI ([4139a6b](https://github.com/langchain-ai/langsmith-java/commit/4139a6bf6cc266a2348f0436a59687a79295965f))
* **cli:** expose runs share and get-url to the CLI ([b1dc0d9](https://github.com/langchain-ai/langsmith-java/commit/b1dc0d9b38f51431e7ce4a56cff377faeaa36b3c))
* **cli:** expose workspaces retrieve, update and delete to the CLI ([4eff68c](https://github.com/langchain-ai/langsmith-java/commit/4eff68c48d85b44a4ab6cab7022cfa2d2f07e589))
* **engine:** scan and fix GitLab projects through a workspace service account ([3881fda](https://github.com/langchain-ai/langsmith-java/commit/3881fda57181ce5859b4bad0e82cf36468e4049b))
* **engine:** scope GitHub fixes to the instance they were opened on ([d2e792c](https://github.com/langchain-ai/langsmith-java/commit/d2e792c8f0747200b3120410e7a5dc13417cfb1d))
* **evaluators:** save decision-model evaluators with the decision_model type ([8219df3](https://github.com/langchain-ai/langsmith-java/commit/8219df3e04f44b7079fde6d55aa487c634765cc9))
* include subtree usage in frontend runs queries ([23d7369](https://github.com/langchain-ai/langsmith-java/commit/23d7369917d03ca9e8a10eea1fc63c727f173964))
* **sandboxes:** add sandbox volumes ([f710df1](https://github.com/langchain-ai/langsmith-java/commit/f710df1d691762269c4daf2212400eaaba51d860))
* **sandboxes:** create non-persistent sandboxes with `persistent: false` (private beta), never billed for storage ([736f97c](https://github.com/langchain-ai/langsmith-java/commit/736f97c048244cdae11d0489a2456e487e4c2039))
* **sandboxes:** embed token-mode service URLs and browser windows with the token kept out of server-visible URLs ([efad02f](https://github.com/langchain-ai/langsmith-java/commit/efad02fc7364e17f69a1a438b292df33224f86f7))
* **sandboxes:** let LangSmith login service URLs be embedded by named origins ([ecb6ee3](https://github.com/langchain-ai/langsmith-java/commit/ecb6ee375223f607a881cb55bbca2ccc63e4ad72))
* **sandboxes:** relay sandbox egress through a customer's network ([472e1b2](https://github.com/langchain-ai/langsmith-java/commit/472e1b24f627e5199e32fb084a59e313f0ec2e5f))
* **sandboxes:** sandbox functions ([b10dfe7](https://github.com/langchain-ai/langsmith-java/commit/b10dfe770d7663266dc1a7d70e38a2f360eda41d))
* **sdks:** stream v2 run, trace and thread queries ([7a5f41a](https://github.com/langchain-ai/langsmith-java/commit/7a5f41ab66073ca39cdd362a595dad6e8b8d46d4))


### Bug Fixes

* align v1 session write responses (LSO-4121, LSO-4130) ([11cffae](https://github.com/langchain-ai/langsmith-java/commit/11cffae52ede1fc630038593f113ef45920ccaf7))
* **sandboxes:** add cursor pagination to registry listing ([764f4f2](https://github.com/langchain-ai/langsmith-java/commit/764f4f24e3cb818d71ab33028088c10b29809127))
* **sdk:** default Java agent creation to EXTERNAL ([b7d9150](https://github.com/langchain-ai/langsmith-java/commit/b7d9150010edda8f9fa6208bc44237f210879761))
* update reference outputs ([15dbb8f](https://github.com/langchain-ai/langsmith-java/commit/15dbb8fad5bde1ce0a36f39d9c9343ea2172d3cd))


### Chores

* remove langsmith-sdk and staging repo leftovers, update SDK docs ([330693e](https://github.com/langchain-ai/langsmith-java/commit/330693ef2416458484e82f57cdea2e2421c2e00d))


### Documentation

* remove the beta label from agent addressing ([15e02e0](https://github.com/langchain-ai/langsmith-java/commit/15e02e0939dade15e7412cf77c0406c3cba11c9e))
* **threads:** bring POST /api/v2/threads/query into API standards compliance ([0084c36](https://github.com/langchain-ai/langsmith-java/commit/0084c36d333cae52fb4f618615706f00267a229c))


### Refactors

* consolidate SDK tooling under sdks ([6779ec4](https://github.com/langchain-ai/langsmith-java/commit/6779ec436ea64e4a165a0adfbd62fdc1904f0559))

## [0.1.0-beta.27](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.26...v0.1.0-beta.27) (2026-10-20)


### Features

* **code-eval-v2:** allow trajectory on code_evaluator_input storage ([e05b843](https://github.com/langchain-ai/langsmith-java/commit/e05b843c9fe80571fdd8cb70ca3229e2e96ab250))
* **code-evals:** require advanced_features for code_evaluator_input ([a0f586c](https://github.com/langchain-ai/langsmith-java/commit/a0f586c0adbce6ac3a6e5fbb4db51efc84234b4a))
* **evaluators:** add a decision evaluator type ([704307e](https://github.com/langchain-ai/langsmith-java/commit/704307e5466243ea46cfcd5e2f4fa87c36c65efe))
* **evaluators:** scope evaluator spend and run rules to an agent ([bc9fe0f](https://github.com/langchain-ai/langsmith-java/commit/bc9fe0fb6e1bb3c6bae440ebaf8c3281b7a65d18))
* **evaluators:** workspace_secrets_keys on code evaluator CRUD ([c578219](https://github.com/langchain-ai/langsmith-java/commit/c57821939a03c50ba4dec3cb6cc7bf829edfd8ce))
* **runs:** add feedback modified_at window to /v2/traces/query ([b67f0cb](https://github.com/langchain-ai/langsmith-java/commit/b67f0cb0be64761080f6509e31668a6a206e25d6))
* **sandboxes:** carry sandbox settings into snapshots with include ([9a4c4cb](https://github.com/langchain-ai/langsmith-java/commit/9a4c4cb47a6270c4c559fba0c1ff6d86fe845f7a))
* **sdk:** expose prompt webhooks in the SDKs and the langsmith CLI ([ee7f66f](https://github.com/langchain-ai/langsmith-java/commit/ee7f66f154f4cd36be93d38b29194b0ebfd8d8c2))
* **sdks:** send OTLP traces to an Agent environment from the Java exporter ([d8f28f5](https://github.com/langchain-ai/langsmith-java/commit/d8f28f5dc3e5cf8a5cf4de24ba1d515a942c2794))


### Bug Fixes

* **sdks:** serialize Java addresses as plain data ([8f205a3](https://github.com/langchain-ai/langsmith-java/commit/8f205a355092dcf83cf76a814640563b845e37a7))
* support Standard Units in sandbox cost breakdowns ([50a5a49](https://github.com/langchain-ai/langsmith-java/commit/50a5a49c03569642ff93b9f6f93ec6be4581619d))


### Performance Improvements

* load sandbox cost pages and totals independently ([7b51f91](https://github.com/langchain-ai/langsmith-java/commit/7b51f914a22a17340901e29e9ec76d0bf399f452))


### Chores

* **sdks:** stop committing generated .stats.yml ([1f1d4e8](https://github.com/langchain-ai/langsmith-java/commit/1f1d4e802c54999416122cfe7f030dfa7ec1b110))


### Build System

* **sdks:** share sandbox mount and proxy config models ([7dd3368](https://github.com/langchain-ai/langsmith-java/commit/7dd33682c1bb304a5851e13232ea7fe20c122950))

## [0.1.0-beta.26](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.25...v0.1.0-beta.26) (2026-10-09)


### Features

* add agent, experiment and evaluator addresses ([#73](https://github.com/langchain-ai/langsmith-java/issues/73)) ([797ad52](https://github.com/langchain-ai/langsmith-java/commit/797ad52e6b6f80beadbbea41e96d7cf683242957))
* **evaluators:** add code_evaluator_input to code evaluator schemas ([13caabb](https://github.com/langchain-ai/langsmith-java/commit/13caabbd8142d0c1f059c6844b4bfc04995ca2ba))
* **feedback:** add feedback_config_id field and expose id on feedback config ([7762ef6](https://github.com/langchain-ai/langsmith-java/commit/7762ef65345c71c4846e767e1e6b7d43f85051ab))
* **runs:** add prompt and completion cost detail metric fields ([7dbee67](https://github.com/langchain-ai/langsmith-java/commit/7dbee67936d7858a2c1f1509d86441a99544739e))
* **runs:** add prompt and completion token detail metric fields ([40bf898](https://github.com/langchain-ai/langsmith-java/commit/40bf898cf296bec055ab7a218213aed23a899861))
* **sessions:** add resolve endpoint to look up a tracing project by address ([c19454d](https://github.com/langchain-ai/langsmith-java/commit/c19454d2cde39889034e0c3f5f7175457ff9dbb8))
* **tracing:** attach revision_id from LANGSMITH_REVISION_ID ([#72](https://github.com/langchain-ai/langsmith-java/issues/72)) ([4e9b563](https://github.com/langchain-ai/langsmith-java/commit/4e9b563c55b597055084329ed09848e4effd5707))

## [0.1.0-beta.25](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.24...v0.1.0-beta.25) (2026-10-07)


### ⚠ BREAKING CHANGES

* **issues:** add required message field to bot mention, remove fix_handoff_bot_user_id
* **feedback:** replace agent_id/agent_environment fields with address string

### Features

* add can_use_teams field to instance info response ([f6279da](https://github.com/langchain-ai/langsmith-java/commit/f6279da67f2cf73ee32cd11ba4e4e8f634bbfe61))
* **feedback:** replace agent_id/agent_environment fields with address string ([873ac18](https://github.com/langchain-ai/langsmith-java/commit/873ac18dff3b16ed1f35f8c5058207818250fb07))
* **issues:** add required message field to bot mention, remove fix_handoff_bot_user_id ([2115f4c](https://github.com/langchain-ai/langsmith-java/commit/2115f4cd7ff0189d4bcf946471c90d3f91040883))


### Bug Fixes

* pin Jackson 3 in example buildscript classpath ([#71](https://github.com/langchain-ai/langsmith-java/issues/71)) ([f9a4ade](https://github.com/langchain-ai/langsmith-java/commit/f9a4ade998f27ae0038f48ffc7d7bb304bdfc975))
* pin patched FreeMarker in Dokka workers ([#67](https://github.com/langchain-ai/langsmith-java/issues/67)) ([bb8bc34](https://github.com/langchain-ai/langsmith-java/commit/bb8bc3420197015e74bdf7924aab2ca6a633e6b5))
* upgrade Jackson to patched dependency versions ([#70](https://github.com/langchain-ai/langsmith-java/issues/70)) ([fe079c1](https://github.com/langchain-ai/langsmith-java/commit/fe079c1e0565e48f8fb0901ec0c29c53edd3406f))

## [0.1.0-beta.24](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.23...v0.1.0-beta.24) (2026-10-02)


### ⚠ BREAKING CHANGES

* **projects:** delete returns 202 with Location header instead of 200

### Features

* add AgentAddress type and address field to runs and feedback ([b2967b4](https://github.com/langchain-ai/langsmith-java/commit/b2967b4d332a1ffbc6b321211155fe5a04a99884))
* add match_headers field to header injection rules ([f2f0475](https://github.com/langchain-ai/langsmith-java/commit/f2f0475c3d4a7cb30b59073e4981fd08fed3566e))
* add require_attachments optional boolean field to request ([9e9caa0](https://github.com/langchain-ai/langsmith-java/commit/9e9caa09379be6faca4181503ccf861dba98d132))
* add slack_handoff and fix_handoff_bot_user_id fields to webhook responses ([bf49ddc](https://github.com/langchain-ai/langsmith-java/commit/bf49ddcad0af18a189b030fbf914896c95cc087e))
* **charts:** add preview method endpoint ([f8909c7](https://github.com/langchain-ai/langsmith-java/commit/f8909c7e047a3e5a2f7674639fcc29c139284be8))
* **datasets:** add delete example endpoint ([06323b1](https://github.com/langchain-ai/langsmith-java/commit/06323b19d0db47e4d15513d0a4400d6bd3937c4c))
* **deployments:** add baseline/preview experiment and dataset id fields ([b557c70](https://github.com/langchain-ai/langsmith-java/commit/b557c70b9f91c825d8adcaa21e5c32acaf481fa1))
* include sandbox IDs in active trace metadata ([#66](https://github.com/langchain-ai/langsmith-java/issues/66)) ([e0cde97](https://github.com/langchain-ai/langsmith-java/commit/e0cde972ab3b70c459c8a9d94e82fdb8b7c63598))
* **info:** add engine_github_web_base_url field to info response ([8a72be0](https://github.com/langchain-ai/langsmith-java/commit/8a72be0ebe5e411b7ba1f25a72c5d862465da07d))
* **issues:** add evidence and runs-analytics metric schemas to Issue model ([1470b30](https://github.com/langchain-ai/langsmith-java/commit/1470b30c22bcbd491aef8a3a07b96b6b3e80f727))
* **issues:** add fixes array to Issue response with new Fix schema ([d912fa3](https://github.com/langchain-ai/langsmith-java/commit/d912fa302704975f38f13b70aa75647ffa3e1345))
* **projects:** add optional extra field to project schema ([18144ea](https://github.com/langchain-ai/langsmith-java/commit/18144ea86be25a7a407a1242a0e410bcc14f510b))
* **runs:** add tag_value_id filter query parameter ([6790e9e](https://github.com/langchain-ai/langsmith-java/commit/6790e9e8b0c76589f5fcafd6eb43bebbc10c7c99))
* **sandboxes:** add csp_sandbox field and new enum values for download-url ([71b43c5](https://github.com/langchain-ai/langsmith-java/commit/71b43c507c76bbfc0e7931cde1071a69c65bb713))


### Bug Fixes

* **evaluators:** type managed_code_evaluator_key as an enum ([f7066c1](https://github.com/langchain-ai/langsmith-java/commit/f7066c139c8f3b855d4229a5b881630a4889fab4))
* **projects:** delete returns 202 with Location header instead of 200 ([4b59190](https://github.com/langchain-ai/langsmith-java/commit/4b59190c4bbfdd9f41a528bff3679002d884b18f))
* **runs:** deprecate error field in favour of extra.error ([2f5d72f](https://github.com/langchain-ai/langsmith-java/commit/2f5d72fe2c7412813d75bf92403152e507049797))
* update Bouncy Castle to 1.85 ([#61](https://github.com/langchain-ai/langsmith-java/issues/61)) ([491be50](https://github.com/langchain-ai/langsmith-java/commit/491be507f5ceaf7dabaf1a780bd34c9220412c1f))


### Reverts

* **stlc:** isolate SDK builds from publishing credentials ([#43780](https://github.com/langchain-ai/langsmith-java/issues/43780)) ([825ce1f](https://github.com/langchain-ai/langsmith-java/commit/825ce1f9f0279331b39d9d20e273cc05816c9362))


### Chores

* **annotation-queues:** note delete items removes active and completed ([e3ba128](https://github.com/langchain-ai/langsmith-java/commit/e3ba1286a801847bc29b5325ea114d8cd3981393))
* **sandboxes:** update access field description for restricted mode ([c49a9a4](https://github.com/langchain-ai/langsmith-java/commit/c49a9a43a947920f1c4a7bc2ae09594054858603))


### Build System

* modernize dependencies ([#62](https://github.com/langchain-ai/langsmith-java/issues/62)) ([2ae6d47](https://github.com/langchain-ai/langsmith-java/commit/2ae6d47261cc7b84d7fbe75676b69cb28ca59b31))

## [0.1.0-beta.23](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.22...v0.1.0-beta.23) (2026-09-21)


### ⚠ BREAKING CHANGES

* **projects:** remove trajectory_evaluators field from project schemas
* **evaluators:** add advanced_features_enabled, remove workspace_secrets_keys
* **threads:** remove conversations, make share_token optional, add SSE
* **sessions:** add trajectory_evaluators field and make it non-nullable

### Features

* add "sum" aggregation type to chart config ([2f7f047](https://github.com/langchain-ai/langsmith-java/commit/2f7f047ee4ca785c9667f07c67e26d1ba13760b5))
* add granularity query parameter to usage metrics endpoint ([3f5545d](https://github.com/langchain-ai/langsmith-java/commit/3f5545db059130459bfc0b448beb50f172d2eef6))
* add trajectory_evaluators field to experiment config ([4e01fdc](https://github.com/langchain-ai/langsmith-java/commit/4e01fdc1687abe98cbe6932792e8325a26b57442))
* **annotation-queues:** add min_start_time and max_start_time filters to list items ([8885359](https://github.com/langchain-ai/langsmith-java/commit/8885359bbb86d1b779207bd57f6b80d75fa657a4))
* **annotation-queues:** add trace start-time filters to items count ([7d29d7a](https://github.com/langchain-ai/langsmith-java/commit/7d29d7a923e387dcbae27831924568a5a1a9c0c3))
* **dashboards:** attach v1→v2 chart conversion preview once per chart instead of per series ([42bd2aa](https://github.com/langchain-ai/langsmith-java/commit/42bd2aa016491c0c4fade559020d4382c998429c))
* **datasets:** return source thread id on examples ([3bfa73c](https://github.com/langchain-ai/langsmith-java/commit/3bfa73c55087c0fec1e3e8d67f61d233de8ea87b))
* **engine:** answerable auto-resolution prompts, and a task that closes on verdicts ([16292b0](https://github.com/langchain-ai/langsmith-java/commit/16292b0933df2d7884cf9fc2200c54f93b2d62da))
* **evaluators:** add advanced_features_enabled, remove workspace_secrets_keys ([fbc65eb](https://github.com/langchain-ai/langsmith-java/commit/fbc65ebbd96962c2e9f630b56555d35b42f02d67))
* **evaluators:** add agent_id filter parameter to list endpoint ([f3f64a2](https://github.com/langchain-ai/langsmith-java/commit/f3f64a2a66fbd1282c78c0a6efa395519c04d58c))
* **evaluators:** add dependencies and workspace_secrets_keys fields ([ecc15f8](https://github.com/langchain-ai/langsmith-java/commit/ecc15f8b891691dd303886ea2487fda23d89d968))
* **evaluators:** add dependencies, build status, and workspace secrets fields ([b958097](https://github.com/langchain-ai/langsmith-java/commit/b9580975e64522f5710870a04e3f6119a201849e))
* **evaluators:** add managed code evaluator key and settings fields ([0f4d259](https://github.com/langchain-ai/langsmith-java/commit/0f4d259e5b84dd8ff90f51269916594516b7f7e4))
* **evaluators:** add require_attachments field to evaluator schemas ([6f49ba5](https://github.com/langchain-ai/langsmith-java/commit/6f49ba57466ab310497cdf07cf7e3b5bb779fc42))
* **feedback:** add optional regex_validator field to feedback schema ([01a4a2c](https://github.com/langchain-ai/langsmith-java/commit/01a4a2c2a71813fc015928ff0d2f0fc8d04074ac))
* **info:** add billing_installation_id field to instance info response ([1e57226](https://github.com/langchain-ai/langsmith-java/commit/1e57226c23fabe1cc919e5ddcd47ddeb8a75c5bc))
* **insights:** add list, update, and delete methods for job configs ([6148d13](https://github.com/langchain-ai/langsmith-java/commit/6148d13d038f8a32463e87776ed329944b654d6a))
* **insights:** map insights configs create endpoint to SDK resource ([c6db960](https://github.com/langchain-ai/langsmith-java/commit/c6db960b80f39b6a2d15b40f810cf26d5074461b))
* **issues:** add activity, severity_exact filters and sort_by options ([53cf175](https://github.com/langchain-ai/langsmith-java/commit/53cf1757b17a8c65d9caccf8f0ab0088e1c79c83))
* **issues:** add include_linear_context param and LinearContext response field ([5054b35](https://github.com/langchain-ai/langsmith-java/commit/5054b3536a2eb1b92067b9f2a8a8f2f099b50683))
* **issues:** add Linear integration fields to issue board responses ([9577baf](https://github.com/langchain-ai/langsmith-java/commit/9577baf0f4caad9a9f7fbdea43d5cdcd2e84e125))
* **issues:** add trace_id filter to list issues endpoint ([2b4fa82](https://github.com/langchain-ai/langsmith-java/commit/2b4fa8240b94e0f49cd3cbc61b523638f9a98402))
* **issues:** add validation_deployment_id, validation_result fields ([0806917](https://github.com/langchain-ai/langsmith-java/commit/080691753939dbbdc2a5a13f8062c82387022d73))
* **obs:** add feedback count to CRUD pane ([6d187be](https://github.com/langchain-ai/langsmith-java/commit/6d187be5a6b929c7bd9466d91d6357b717923dec))
* **product-feedback:** add submit and retrieve product feedback endpoints ([1d01bec](https://github.com/langchain-ai/langsmith-java/commit/1d01becf974f0fa81aa801029072f17b55898c68))
* **registries:** add provider and repository_search_mode fields ([2ae6024](https://github.com/langchain-ai/langsmith-java/commit/2ae6024e052c55d716131aa053484623f2fb297a))
* **repos:** add typed directory entry and selector models ([f22c297](https://github.com/langchain-ai/langsmith-java/commit/f22c2970a96dbdeefaf0b0dd51d3b6cd998ce808))
* **runs:** add ls_user_id field and LS_USER_ID select enum value ([8c91b51](https://github.com/langchain-ai/langsmith-java/commit/8c91b517f54046f650c22683d52ae377aa37b6e9))
* **runs:** add trace_filter and tree_filter query parameters ([2285d98](https://github.com/langchain-ai/langsmith-java/commit/2285d9815d761696a87d6e003a8d4bc899428995))
* **runs:** add trajectory_id as a valid group_by value ([c8568ec](https://github.com/langchain-ai/langsmith-java/commit/c8568ec3ac8594192f33b8750814ca144eb6df7d))
* **sandbox:** add hand-written Java sandbox client ([#54](https://github.com/langchain-ai/langsmith-java/issues/54)) ([b5ee963](https://github.com/langchain-ai/langsmith-java/commit/b5ee963b8a49e989db98c17fc01ef00760bd4955))
* **sandboxes:** add access field to service-url for durable LangSmith login mode ([fd514c4](https://github.com/langchain-ai/langsmith-java/commit/fd514c44672d0dee3219f4c5c7ef7b82752f9f3f))
* **sandboxes:** add access_delegation field to sandbox create and response ([292b1d9](https://github.com/langchain-ai/langsmith-java/commit/292b1d9508c6c4b1fd86d7d5a4b5b2a2619c86b8))
* **sandboxes:** add AWS IAM role auth fields to registry create and update ([448f462](https://github.com/langchain-ai/langsmith-java/commit/448f462ca5d21e5818cb808986dbf29082f23931))
* **sandboxes:** add csp_sandbox_flags and csp_source_bundles to download-url ([fd08488](https://github.com/langchain-ai/langsmith-java/commit/fd084885f7f99d849e4b71018134374ca0f1ccc9))
* **sandboxes:** add cursor pagination and sort_order to sandbox list ([7f49284](https://github.com/langchain-ai/langsmith-java/commit/7f49284585a8d784bfb743db5882ac65baa002b6))
* **sandboxes:** add cursor pagination and sort_order to snapshot list ([49f9b1b](https://github.com/langchain-ai/langsmith-java/commit/49f9b1b56810b4ca46b970563729d2e4a6a8f329))
* **sandboxes:** add delegated_from_sandbox_id field to audit log context ([6eb1f31](https://github.com/langchain-ai/langsmith-java/commit/6eb1f3189d6e315f633f6860ce9b661c99d51858))
* **sandboxes:** add description field to snapshots and proxy config ([7e6d27f](https://github.com/langchain-ai/langsmith-java/commit/7e6d27f04321dcd5b9dbd3c71bf1eac5ba443e49))
* **sandboxes:** add generate_download_url method for sandbox files ([d90b82b](https://github.com/langchain-ai/langsmith-java/commit/d90b82bec1a12e41999e8c3f39e6acf865f7e44c))
* **sandboxes:** add IAM role auth config variants for AWS proxy and mounts ([c2cbdd1](https://github.com/langchain-ai/langsmith-java/commit/c2cbdd18db7c843ef85b04ecf831082e58b2cbe8))
* **sandboxes:** add list and delete service URL sharing endpoints ([95cb327](https://github.com/langchain-ai/langsmith-java/commit/95cb327a045e60fa2911b1066eabdbcf7fa435fb))
* **sandboxes:** add list_usage_costs endpoint for hourly sandbox costs ([019e3e5](https://github.com/langchain-ai/langsmith-java/commit/019e3e5a54efe3d2df3e53f0cca3f8f990e64a2a))
* **sandboxes:** add run_config to sandbox, snapshot, and exec command schemas ([fb88daf](https://github.com/langchain-ai/langsmith-java/commit/fb88daf4f32a10b6f6219093afac847c8d2e05de))
* **sandboxes:** Docker-style tags, names, and permissions for snapshots ([7a2d4f0](https://github.com/langchain-ai/langsmith-java/commit/7a2d4f0bb3a9e88171ae264392cadb11db21bbff))
* **sessions:** add trajectory_evaluators field and make it non-nullable ([33dd3d1](https://github.com/langchain-ai/langsmith-java/commit/33dd3d17e3918a3f4d97b7dac05c9adc1a73cc8b))
* **threads:** add aggregate thread stats endpoint ([1bb023e](https://github.com/langchain-ai/langsmith-java/commit/1bb023e86afd5520980845aa8d22839b31e62e9b))
* **threads:** add filter field to query thread stats request ([aed609f](https://github.com/langchain-ai/langsmith-java/commit/aed609f0cba25e37c7144ab12fb32458e3d25e25))
* **threads:** add sandbox activation endpoint ([50baee0](https://github.com/langchain-ai/langsmith-java/commit/50baee03e5265c6f2a7674234369ec91fc0d25cd))
* **threads:** add support for tree, trace, and thread filter in /v2/threads/query ([2ca4b84](https://github.com/langchain-ai/langsmith-java/commit/2ca4b841491fd11d6cd7e929ed409d2fd88d95f1))
* **threads:** add turn_number field and TURN_NUMBER select option to thread traces ([bcb8613](https://github.com/langchain-ai/langsmith-java/commit/bcb8613c96d0b2caee5bbd3efa12b6b6e839961e))
* **threadshare:** add thread share mint, revoke, and read-state [LSO-3432] ([2e09757](https://github.com/langchain-ai/langsmith-java/commit/2e09757ee235c0e0c1c0ae5c1241ec3ab824d8f6))
* **threads:** remove conversations, make share_token optional, add SSE ([5bc8fa0](https://github.com/langchain-ai/langsmith-java/commit/5bc8fa0b54cf66fa71cdf78357f32a5a185602e4))


### Bug Fixes

* build, lint, and test failures (feat(secrets): add read_org_encrypted_secrets permission scope) ([515d29b](https://github.com/langchain-ai/langsmith-java/commit/515d29b6c3d8e98404bbceaf87371c3b27113cd5))
* constrain vulnerable buildscript dependencies ([#57](https://github.com/langchain-ai/langsmith-java/issues/57)) ([ff4fc75](https://github.com/langchain-ai/langsmith-java/commit/ff4fc7546f8550922ced1af06d96fca1347d8499))
* **evaluators:** scope spend/traces/limits to the selected application [LSE-2754] ([b3a8274](https://github.com/langchain-ai/langsmith-java/commit/b3a827473ec6088a080562d1a7fd225c4179deaa))
* **fleet:** route agent delete through the platform directories route [AB-3257] ([28251aa](https://github.com/langchain-ai/langsmith-java/commit/28251aa4dd1d96fbd981b13d2ed62a820dc4c354))
* patch August Dependabot alerts ([#56](https://github.com/langchain-ai/langsmith-java/issues/56)) ([e0560a9](https://github.com/langchain-ai/langsmith-java/commit/e0560a98bbdecd9b1419a8901ef0c5c32ea13970))
* patch Tomcat vulnerabilities in Spring Boot example ([#58](https://github.com/langchain-ai/langsmith-java/issues/58)) ([2c09ebd](https://github.com/langchain-ai/langsmith-java/commit/2c09ebd3982583b4883e42e3ad9e04ff4d14c265))
* **projects:** remove trajectory_evaluators field from project schemas ([351ca7f](https://github.com/langchain-ai/langsmith-java/commit/351ca7f3c00b2692f0ba9bc7b62e384b8f9787eb))
* **sandboxes:** warn on memory-per-vCPU ratio violations and widen the tolerance ([964a0a6](https://github.com/langchain-ai/langsmith-java/commit/964a0a6b26866c01be9f9053d2bb0cb3f8be9944))


### Chores

* annotate share_tokens items with uuid format ([2cc50c6](https://github.com/langchain-ai/langsmith-java/commit/2cc50c669546e58c305b45dda77840ed6d736e9c))
* **evaluators:** update delete and patch endpoint descriptions ([4183d02](https://github.com/langchain-ai/langsmith-java/commit/4183d028d5c211c39245ad6c4bd391e2eb05d85e))
* regenerate from spec description updates ([627e1f6](https://github.com/langchain-ai/langsmith-java/commit/627e1f60633e660a6805c48e1e886b26090b3dbd))
* **sandboxes:** update snapshot endpoint descriptions ([52d2cab](https://github.com/langchain-ai/langsmith-java/commit/52d2cab0b567cff298a0184cbdd4464c6aee95a9))
* update deprecation notice URLs for runs and datasets migration guides ([4ee5bed](https://github.com/langchain-ai/langsmith-java/commit/4ee5bed7023903ca767744a8f33fcc82706d7bb9))
* update evaluator description text to use "Tuned Evaluators ([ee31f23](https://github.com/langchain-ai/langsmith-java/commit/ee31f23856ae630a141a9511fcc55649f8314568))
* update offset parameter description to note 100000 limit ([d8a2653](https://github.com/langchain-ai/langsmith-java/commit/d8a265393896e8c0e7312bb40a2857c8e1e39165))


### Documentation

* refresh CONTRIBUTING for the staging/production contribution flow ([#55](https://github.com/langchain-ai/langsmith-java/issues/55)) ([aec05cf](https://github.com/langchain-ai/langsmith-java/commit/aec05cf5f7041fee736b89ad610ca34c1780911e))

## [0.1.0-beta.22](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.21...v0.1.0-beta.22) (2026-07-31)


### Chores

* note light-review expectation on generated SDK release PRs ([#53](https://github.com/langchain-ai/langsmith-java/issues/53)) ([c9f5168](https://github.com/langchain-ai/langsmith-java/commit/c9f51683ce4f58d647eaf91dd3b70dbd70d12ce8))

## [0.1.0-beta.21](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.20...v0.1.0-beta.21) (2026-07-30)


### Bug Fixes

* **evaluation:** don't post comparative feedback without a session_id ([#52](https://github.com/langchain-ai/langsmith-java/issues/52)) ([714a32c](https://github.com/langchain-ai/langsmith-java/commit/714a32cc62b2528be49070d1477e50769aba9ab8))


### Documentation

* **feedback:** document session_id as required on feedback creation ([8abc50a](https://github.com/langchain-ai/langsmith-java/commit/8abc50af55b11c8f856ef3bdb89687f3c2a1821d))

## [0.1.0-beta.20](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.19...v0.1.0-beta.20) (2026-07-30)


### Features

* **annotation-queues:** rename items wire field session_id to project_id ([02f1aeb](https://github.com/langchain-ai/langsmith-java/commit/02f1aeb12c4ff72c3d234c79f8a7392266f4c627))
* **backend:** allow storing markdown / text blocks as charts in /v1/charts/{...} endpoints ([06cdab2](https://github.com/langchain-ai/langsmith-java/commit/06cdab251930846bfa9d23cd9cc852ab5e5798eb))
* expose annotation queue item APIs publicly [LSE-2550] ([2fdc70b](https://github.com/langchain-ai/langsmith-java/commit/2fdc70b11abf451eb0ac62772e99ef1deeb59cfb))
* **smith-go:** declare v2 endpoints under /api/v2 in the OpenAPI spec ([5535473](https://github.com/langchain-ai/langsmith-java/commit/553547325fd5b245fe9aa1ca8ba72cb75e063904))


### Bug Fixes

* **annotation-queues:** document item endpoints at their served path ([02b1bda](https://github.com/langchain-ai/langsmith-java/commit/02b1bda78f9c719720103f0f408db37bcca947f8))
* **evaluators:** show an evaluator's current name wherever it's attached [LSE-2687] ([3d2ec89](https://github.com/langchain-ai/langsmith-java/commit/3d2ec89e0436ba6bf48612ef239ca1d579a3adc4))
* remove internal annotation queue API docs ([2c5d0dc](https://github.com/langchain-ai/langsmith-java/commit/2c5d0dcd28c4210c81879b5776f73d7610520648))
* **runs:** restore optional session on public dataset stats endpoint ([b922c8e](https://github.com/langchain-ai/langsmith-java/commit/b922c8e220899972978256016e97e9245c6d0c9f))
* strip a trailing /api or /api/v1 from the configured base URL ([#51](https://github.com/langchain-ai/langsmith-java/issues/51)) ([383fbdb](https://github.com/langchain-ai/langsmith-java/commit/383fbdb431a6360c5b94774c4a270e98f491e92d))
* **threads:** make trace_id in list_traces respect the selects contract ([fd6269b](https://github.com/langchain-ai/langsmith-java/commit/fd6269b8655d49c24dbd6bc1fe6e9c460a8debd6))


### Chores

* **info:** remove legacy Python /info endpoint, serve from smith-go ([3d6f9eb](https://github.com/langchain-ai/langsmith-java/commit/3d6f9eb532da5526be9e9d12d0f619ca74fd9b32))

## [0.1.0-beta.19](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.18...v0.1.0-beta.19) (2026-07-23)


### Features

* **backend:** Allow storing grid layout to custom dashboards ([8aded40](https://github.com/langchain-ai/langsmith-java/commit/8aded40800f6096880f43d2ef51a07963dec65e5))
* **backend:** update CRUD endpoint to allow retrieving / storing chart series metadata ([aa4be05](https://github.com/langchain-ai/langsmith-java/commit/aa4be05c111d702aa801cba4acbda69e0a5da7a6))
* **host:** p50/p99 run queue wait-time chart in project monitoring [LSD-1547] ([f660828](https://github.com/langchain-ai/langsmith-java/commit/f6608288d483e0041c6e0fe643f6881f3c1a3a68))
* **sandboxes:** free-form labels on sandboxes and snapshots ([6165434](https://github.com/langchain-ai/langsmith-java/commit/6165434d21025dfaeef22b4a63e31a0f0e4977a1))
* **sandboxes:** let proxy rules contribute sandbox env vars ([eace8c3](https://github.com/langchain-ai/langsmith-java/commit/eace8c3f9903e180fc7e9cfbaf0a13a7a91a5635))


### Bug Fixes

* **evaluators:** persist and wire through playground_settings_id for llm-as-judge oauth models [part of ENT-1402] ([b072b2e](https://github.com/langchain-ai/langsmith-java/commit/b072b2e2fcf6dafd32cb0213e02127a82ab0659a))
* **runs:** require session in POST /runs/stats ([056dbd3](https://github.com/langchain-ai/langsmith-java/commit/056dbd3673294fcd1fbc564d4332ba38c151ec6b))
* support last_queued_at in v2 runs query ([e7fe407](https://github.com/langchain-ai/langsmith-java/commit/e7fe407f74819ac775fcc092289d9dcfaafc036d))


### Reverts

* **runs:** require session in POST /runs/stats ([95da1e9](https://github.com/langchain-ai/langsmith-java/commit/95da1e9b944058f30b5274c882f4669933b8bbfd))


### Refactors

* **runs:** remove SmithDB v2 endpoint flag [LSO-3391] ([aece72d](https://github.com/langchain-ai/langsmith-java/commit/aece72d035ca24eb8ee94236d301f7610b18eefc))

## [0.1.0-beta.18](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.17...v0.1.0-beta.18) (2026-07-20)


### Features

* **runs:** add GET /v2/runs/{run_id}/url endpoint and SDK runs.get_url method ([57da309](https://github.com/langchain-ai/langsmith-java/commit/57da3096437fe210865bab3a7560eff50d20feef))


### Bug Fixes

* build, lint, and test failures (feat(gateway): rate limit policy CRUD, validation, and materialization [ENT-1138]) ([388984c](https://github.com/langchain-ai/langsmith-java/commit/388984c00503fe2dd39aacb93fe4053ae2030d43))

## [0.1.0-beta.17](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.16...v0.1.0-beta.17) (2026-07-17)


### Features

* **runs/v2:** make start_time optional in GET /v2/runs/:id ([101472f](https://github.com/langchain-ai/langsmith-java/commit/101472f4ce1210028bb37a577a3992a49511af40))


### Chores

* remove stlc-promote-to-main workflow ([#45](https://github.com/langchain-ai/langsmith-java/issues/45)) ([df8f95a](https://github.com/langchain-ai/langsmith-java/commit/df8f95af97e784a035da210551d5aa17c63608c3))


### Documentation

* minor rewording of List Commits endpoint description ([2f1ca87](https://github.com/langchain-ai/langsmith-java/commit/2f1ca870dd9a60016d2c0bad66b1ece2826d41da))

## [0.1.0-beta.16](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.15...v0.1.0-beta.16) (2026-07-17)


### Features

* add run rule evaluator tracing flag [LSO-3323] ([d53da42](https://github.com/langchain-ai/langsmith-java/commit/d53da42ffaa0d5072409f45d4398a03741013c6a))
* **engine:** issue lifecycle backend + webhook status filter (2/8) ([cbc0080](https://github.com/langchain-ai/langsmith-java/commit/cbc00807ee3991638b76430095c521243bcf5675))
* **feedback:** support GET /feedback for thread AQs ([5052542](https://github.com/langchain-ai/langsmith-java/commit/50525423cca7d2024be967a074267a97068c33ed))


### Bug Fixes

* **datasets:** serve public dataset sessions via Go, fixing SmithDB-only 501 ([8eb0670](https://github.com/langchain-ai/langsmith-java/commit/8eb067064eedc528a7e3381e9a84c9bceff0886f))
* patch 6 high-severity security alerts ([#42](https://github.com/langchain-ai/langsmith-java/issues/42)) ([8b1dff9](https://github.com/langchain-ai/langsmith-java/commit/8b1dff9a1ed8a7982278f393ca2859a3d96a97a0))
* remove July 2026 premier plan ([1409dd8](https://github.com/langchain-ai/langsmith-java/commit/1409dd89d8da75b5650ca15509c6e73d545364df))


### Chores

* new unshare endpoint that doesn't require lookup ([8391078](https://github.com/langchain-ai/langsmith-java/commit/839107858ca208c7238ef83e4fbd9379e31bf220))
* Stainless SDK methods for V2 public-run APIs ([306a079](https://github.com/langchain-ai/langsmith-java/commit/306a079479b914fc67a0d7627f29c8c95b6b5c4c))

## [0.1.0-beta.15](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.14...v0.1.0-beta.15) (2026-07-15)


### Features

* add July 2026 startup and premier plan tiers ([b2ed882](https://github.com/langchain-ai/langsmith-java/commit/b2ed882d0edd038733fcdeda5448519a5f4dfe9b))
* **context-hub:** fire commit webhook and deliver async ([2c9704f](https://github.com/langchain-ai/langsmith-java/commit/2c9704f3c0151bd51ff57ecc54edbcfb527e61d7))
* **sandboxes:** add preserve_memory_on_stop create attribute ([99fe7db](https://github.com/langchain-ai/langsmith-java/commit/99fe7dbe33f3a0bb8709577bcd08a3f24113d5e4))


### Chores

* update smithdb proto generated code ([d35ada2](https://github.com/langchain-ai/langsmith-java/commit/d35ada22c7e73d60b6fc44185d7a65a99a4255e1))

## [0.1.0-beta.14](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.13...v0.1.0-beta.14) (2026-07-14)


### Features

* **dashboards:** convert prebuilts to v2 charts on clone [LSO-3306, LSO-3322] ([0a29041](https://github.com/langchain-ai/langsmith-java/commit/0a2904189719cead7198fcc1765e2c44ab36dec9))
* **evaluators:** expose is_managed on Go evaluator reads [LSE-2532] ([17551de](https://github.com/langchain-ai/langsmith-java/commit/17551decf77e4e2141473fe9cdbf33ea4b4648b6))
* forward filter param to thread stats API ([12185be](https://github.com/langchain-ai/langsmith-java/commit/12185beb4cf348a4252af15257ae2b0133027a42))
* **sdk:** wire annotation-queue runs/by-key into stainless [LSAQ-141] ([18d7867](https://github.com/langchain-ai/langsmith-java/commit/18d7867206e7b66a91a3d4452811636aa173e55c))


### Bug Fixes

* patch remaining Java security alerts ([#38](https://github.com/langchain-ai/langsmith-java/issues/38)) ([e639046](https://github.com/langchain-ai/langsmith-java/commit/e639046090177450d005f9fa511d4c03a565a504))
* **smith-go:** default time bounds for POST /v2/threads/query ([63bde3c](https://github.com/langchain-ai/langsmith-java/commit/63bde3c6e4ef1c470a82a7814dd5f6083f98c110))
* **smith-sdks:** name thread stats response model ThreadStats ([1893f83](https://github.com/langchain-ai/langsmith-java/commit/1893f83cf27ed269a62fba637c829e31c1a94bf8))


### Refactors

* **sandboxes:** make context hub sync a generic mount ([9cfd26b](https://github.com/langchain-ai/langsmith-java/commit/9cfd26bef9d4efc3d66d25f6a54f2224393d935b))

## [0.1.0-beta.13](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.12...v0.1.0-beta.13) (2026-07-08)


### Features

* Adds attachment support to Java multipart requests ([#33](https://github.com/langchain-ai/langsmith-java/issues/33)) ([38646cb](https://github.com/langchain-ai/langsmith-java/commit/38646cb1fabc1155b36ea8db43c69f2dd38dede9))
* **backend:** extend_trace_retention field for annotation queue adds ([38646cb](https://github.com/langchain-ai/langsmith-java/commit/38646cb1fabc1155b36ea8db43c69f2dd38dede9))


### Bug Fixes

* re-emit commits missed by release-please due to timestamp ordering ([#181](https://github.com/langchain-ai/langsmith-java/issues/181)) ([38646cb](https://github.com/langchain-ai/langsmith-java/commit/38646cb1fabc1155b36ea8db43c69f2dd38dede9))


### Refactors

* **sandboxes:** resolve default sandbox via snapshot tag instead of blueprint ([38646cb](https://github.com/langchain-ai/langsmith-java/commit/38646cb1fabc1155b36ea8db43c69f2dd38dede9))

## [0.1.0-beta.12](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.11...v0.1.0-beta.12) (2026-07-08)


### ⚠ BREAKING CHANGES

* **stainless:** skip sessions resource for python and typescript

### Features

* **managed-eval:** expose is_managed_evaluator on run-rule read/write paths ([8e17124](https://github.com/langchain-ai/langsmith-java/commit/8e17124b681e504789b3bcb7b03653e327339d1a))
* **smith-sdks:** expose threads and traces v2 endpoints in public SDK ([3bc6173](https://github.com/langchain-ai/langsmith-java/commit/3bc61733286b179f5567439dd65cf94e6faff571))
* **stainless:** skip sessions resource for python and typescript ([d71cff9](https://github.com/langchain-ai/langsmith-java/commit/d71cff9f592c797a6b7383755ebfde6feea7e7c6))


### Bug Fixes

* remove duplicate threads/traces declarations in client impls ([#35](https://github.com/langchain-ai/langsmith-java/issues/35)) ([fdba8e6](https://github.com/langchain-ai/langsmith-java/commit/fdba8e6123bda467312acd260ef7cf20e21dba9b))
* **smith-sdks:** remove dead retrieve_thread_preview SDK mapping ([585b12d](https://github.com/langchain-ai/langsmith-java/commit/585b12dd2672808df97c6221c783342e17dd6755))
* **smith-sdks:** rename dataset runs POST methods from create to query ([4513b3f](https://github.com/langchain-ai/langsmith-java/commit/4513b3ffb05b51ec5be3e5f394d312726de1dd13))


### Chores

* **stainless:** skip all datasets endpoints in Python/TS SDKs except experiment-runs ([6ab6fa2](https://github.com/langchain-ai/langsmith-java/commit/6ab6fa281f3f9db790121a94d20a32323e56dc80))

## [0.1.0-beta.11](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.10...v0.1.0-beta.11) (2026-07-02)


### ⚠ BREAKING CHANGES

* disallow run_count session sort

### Bug Fixes

* restore title/additionalProperties on v2 RunResponse JSON fields for Stainless ([e3b4784](https://github.com/langchain-ai/langsmith-java/commit/e3b478437ef307d6895f0256b4945e68f5e32a23))


### Refactors

* disallow run_count session sort ([a00b1f1](https://github.com/langchain-ai/langsmith-java/commit/a00b1f18ca2c9b6048f4789df0da60704852a79a))

## [0.1.0-beta.10](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.9...v0.1.0-beta.10) (2026-07-01)


### Features

* **evaluation:** add core evaluate() param parity ([#17](https://github.com/langchain-ai/langsmith-java/issues/17)) ([7d9a2fa](https://github.com/langchain-ai/langsmith-java/commit/7d9a2fafd45c60dbe11852c1c4c74565c4517595))


### Bug Fixes

* **ci:** add GH_REPO to release-please trigger publish step ([#24](https://github.com/langchain-ai/langsmith-java/issues/24)) ([10a1f9b](https://github.com/langchain-ai/langsmith-java/commit/10a1f9bcbbf662e048b4e4f0a1bb4e9a29f18bc7))
* update hand-written code to use RunIngest after stainless rename ([#25](https://github.com/langchain-ai/langsmith-java/issues/25)) ([4d45358](https://github.com/langchain-ai/langsmith-java/commit/4d45358e0ef8c0df8905cc3f927a495af2bcbeca))


### Chores

* **examples:** dual-write source run lookup coordinates in Python ([2d4900b](https://github.com/langchain-ai/langsmith-java/commit/2d4900b16bdda9512fa71368dd03f4729f55620a))
* **stainless:** rename run models in runs resource ([2f0ce40](https://github.com/langchain-ai/langsmith-java/commit/2f0ce40b862dc33d52ff8cb0fb8d50fde790ef73))

## [0.1.0-beta.9](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.8...v0.1.0-beta.9) (2026-06-29)


### ⚠ BREAKING CHANGES

* **api:** document v2 experiment-runs and de-publicize legacy dataset endpoints
* **backend:** accept float value for percentile metric [LS-000]

### Features

* add GET endpoint to retrieve single workspace by id [closes ([34f1c52](https://github.com/langchain-ai/langsmith-java/commit/34f1c52fc1088310910de4f21670e2a4d41d196b))
* add GET endpoint to retrieve single workspace by id [closes ENT-508] ([cdbd369](https://github.com/langchain-ai/langsmith-java/commit/cdbd36936fde80c7c3dea773deefd2789d0feecf))
* **api:** document v2 experiment-runs and de-publicize legacy dataset endpoints ([387526f](https://github.com/langchain-ai/langsmith-java/commit/387526fd3ac9e892de0786be5b538c53d2f40049))
* **evaluation:** add Java evaluate orchestrator ([#8](https://github.com/langchain-ai/langsmith-java/issues/8)) ([34f1c52](https://github.com/langchain-ai/langsmith-java/commit/34f1c52fc1088310910de4f21670e2a4d41d196b))
* **evaluation:** add Java evaluate orchestrator ([#8](https://github.com/langchain-ai/langsmith-java/issues/8)) ([d1420ef](https://github.com/langchain-ai/langsmith-java/commit/d1420efd7a9c307d8b99d64ac57e3f0f26b1580b))
* **sandbox-host:** per-VM cgroups for CPU bursting (2x), fractional ([34f1c52](https://github.com/langchain-ai/langsmith-java/commit/34f1c52fc1088310910de4f21670e2a4d41d196b))
* **sandbox-host:** per-VM cgroups for CPU bursting (2x), fractional vCPU, and sustained-burst limiting ([49bf68d](https://github.com/langchain-ai/langsmith-java/commit/49bf68d74763138fa7894d0e04eb1b73e72e82b3))
* **sandboxes:** expose registry CRUD and generate Python/TypeScript SDK ([34f1c52](https://github.com/langchain-ai/langsmith-java/commit/34f1c52fc1088310910de4f21670e2a4d41d196b))
* **sandboxes:** expose registry CRUD and generate Python/TypeScript SDK clients ([cfed196](https://github.com/langchain-ai/langsmith-java/commit/cfed196979dce85b747a4171cb1dcacb38f88641))


### Bug Fixes

* **backend:** accept float value for percentile metric [LS-000] ([e885608](https://github.com/langchain-ai/langsmith-java/commit/e88560861c9f3de50e7448b97d2cde1cfdfbca46))
* trigger publish-sonatype workflow after release-please creates a ([34f1c52](https://github.com/langchain-ai/langsmith-java/commit/34f1c52fc1088310910de4f21670e2a4d41d196b))
* trigger publish-sonatype workflow after release-please creates a release ([#13](https://github.com/langchain-ai/langsmith-java/issues/13)) ([70edc45](https://github.com/langchain-ai/langsmith-java/commit/70edc4514cfc54a98fbf5605795a386b8149300d))

## [0.1.0-beta.8](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.7...v0.1.0-beta.8) (2026-06-25)


### ⚠ BREAKING CHANGES

* **sandboxes:** default S3 mount endpoint
* **sandboxes:** add ArtifactFS git mounts
* **sandboxes:** add gcs bucket mounts

### Features

* **abac:** add tag_value_ids to dataset creation endpoints ([280a374](https://github.com/langchain-ai/langsmith-java/commit/280a37489da492957d07773692e5ae62140d98d0))
* **abac:** add tag_value_ids to prompt creation endpoints [ENT-1176] ([f3ce273](https://github.com/langchain-ai/langsmith-java/commit/f3ce273a028c0de24171835d854edb4c69268d91))
* **abac:** add tag_value_ids to tracer session creation ([f859585](https://github.com/langchain-ai/langsmith-java/commit/f859585592c616310f02f91d8f0f6822ab9be17d))
* add online evaluator endpoints to stainless config ([77d19d3](https://github.com/langchain-ai/langsmith-java/commit/77d19d324195ca6a93b51ea74aaa4484fb7a2cef))
* adding time to first token for experiment metrics ([5a6bddd](https://github.com/langchain-ai/langsmith-java/commit/5a6bddd241bb95b0d176d70ae36c810a8157177d))
* **backend:** allow retrieving and storing V2 charts in database [LSO-2799] ([b86e854](https://github.com/langchain-ai/langsmith-java/commit/b86e854687089b26205de336c8c99d994fd57369))
* end-to-end OAuth bearer for Playground [part of ENT-760] ([77f12e3](https://github.com/langchain-ai/langsmith-java/commit/77f12e3a6e6d627a0e2309ecd35396abb01448ac))
* **evaluation:** Java evaluate() primitives ([#7](https://github.com/langchain-ai/langsmith-java/issues/7)) ([a82b5c8](https://github.com/langchain-ai/langsmith-java/commit/a82b5c88fc08de041e78657d368c2b0359196248))
* **fleet:** frontend passes typed fields (closes AB-000) ([bbbcf7b](https://github.com/langchain-ai/langsmith-java/commit/bbbcf7bf4027f95b13f2a0bffe18564da3fcfbe9))
* **group-stats:** back thread stats with SmithDB ([7f24878](https://github.com/langchain-ai/langsmith-java/commit/7f24878418347b187fbc2c7064c52725de775c8b))
* **hub:** add include_owners to repos list for Fleet [closes AB-2537] ([10f1d65](https://github.com/langchain-ai/langsmith-java/commit/10f1d6506332402672366470117774db374350a6))
* make online evaluator retention opt-in (backend) ([e480cd4](https://github.com/langchain-ai/langsmith-java/commit/e480cd4104a22b71607aca0f209b416320fe62e0))
* **run-rules:** per-action trace-retention control for automations [LSO-2749] ([3c218e9](https://github.com/langchain-ai/langsmith-java/commit/3c218e98bc255847a60b75499d9230372468adb6))
* **runs/v2:** expose runs v2 endpoints publicly with stainless config ([48c283c](https://github.com/langchain-ai/langsmith-java/commit/48c283c7a7448b03b52185053a578027005bbdbd))
* **sandboxes:** add ArtifactFS git mounts ([2ddc687](https://github.com/langchain-ai/langsmith-java/commit/2ddc687610df41bf15429b2492fd85cbcff86472))
* **sandboxes:** add GCP proxy auth flow ([fd2980c](https://github.com/langchain-ai/langsmith-java/commit/fd2980ce69f3be63a0fd44922f08f72a0a6d9ac2))
* **sandboxes:** add gcs bucket mounts ([87e3acb](https://github.com/langchain-ai/langsmith-java/commit/87e3acbb7b1d871a44e82472ff7fbce8669395de))
* **sandboxes:** add sandbox env var support ([da0fc7b](https://github.com/langchain-ai/langsmith-java/commit/da0fc7b507828609f0264e90a50f6f8910ce9567))
* **sandboxes:** filter lists by creator [INF-1492] ([bb9f973](https://github.com/langchain-ai/langsmith-java/commit/bb9f973f41a930ed23d33ee42deeaaaba4d07c35))
* **sandboxes:** move mounts under mount_config ([734a828](https://github.com/langchain-ai/langsmith-java/commit/734a8285cd37d10e9676e67ae8fa98b6420514b0))
* **sandboxes:** proxy runtime routes through platform backend [INF-0000] ([7cb70fc](https://github.com/langchain-ai/langsmith-java/commit/7cb70fc3e3dc71788c9ad66360dbcf4d577a098d))
* **sandboxes:** resolve AWS proxy rule secrets ([cb519f9](https://github.com/langchain-ai/langsmith-java/commit/cb519f93d44d0a34633cae88c0fa79a4c3db182b))
* **sandboxes:** set AWS proxy compatibility env ([6bbe522](https://github.com/langchain-ai/langsmith-java/commit/6bbe522f0a167e6671c5528eec2fa95dde0b680e))
* **sandboxes:** snapshot memory from stopped boxes + honor restore_memory in v2 [INF-0000] ([79647d1](https://github.com/langchain-ai/langsmith-java/commit/79647d1579da9cdc6027f7922075ddb489e9601a))
* **stats:** add include_details param to /runs/stats for backwards compat ([49039f2](https://github.com/langchain-ai/langsmith-java/commit/49039f277018a60f46af85108a30815609c8482c))


### Bug Fixes

* **evaluators:** show code evaluator trace counts [LSE-2359] ([3f3a0c9](https://github.com/langchain-ai/langsmith-java/commit/3f3a0c9c30fc61198a19b27c7b3c6b8e5aa444c6))
* **sandboxes:** default S3 mount endpoint ([54d105e](https://github.com/langchain-ai/langsmith-java/commit/54d105ef91e0c65de0f2a77ccc7e794570da15cb))
* **sandboxes:** use built-in gcp proxy host matching ([ac8da0f](https://github.com/langchain-ai/langsmith-java/commit/ac8da0f77c706c7fc072842d5ec4e95b4f82a2d7))
* **tests:** remove duplicate retrieve() method in RunServiceTest ([#10](https://github.com/langchain-ai/langsmith-java/issues/10)) ([ba419de](https://github.com/langchain-ai/langsmith-java/commit/ba419de13e4749f8427a98b1572bc1764404dd20))


### Chores

* add release-please workflow ([#11](https://github.com/langchain-ai/langsmith-java/issues/11)) ([65b5b9a](https://github.com/langchain-ai/langsmith-java/commit/65b5b9ae402be8b84253d5ca7c255bd188c0e415))
* add stlc sync and promotion workflows ([#5](https://github.com/langchain-ai/langsmith-java/issues/5)) ([f00fef5](https://github.com/langchain-ai/langsmith-java/commit/f00fef565e6c5c5edfa651223790e8e9cf90c317))
* **fleet:** add param to list threads [closes AB-2522] ([8b85e16](https://github.com/langchain-ai/langsmith-java/commit/8b85e16472982a2821e82a6677c843d0565d17f3))
* **smith-sdks:** update Java SDK stainless custom-code tracking file ([17bb73a](https://github.com/langchain-ai/langsmith-java/commit/17bb73a0061627a86d2ed1dba19316dcdfaf9c6d))


### Refactors

* **playground:** remove legacy experiment endpoints [LSO-2230] ([370b940](https://github.com/langchain-ai/langsmith-java/commit/370b940a1ca252f0198b49d315749dc5d9282714))
* rename field to match prev trace retention fields ([b963cab](https://github.com/langchain-ai/langsmith-java/commit/b963cab6c63f10bed9a7a1237b6df12c111be9d4))

## 0.1.0-beta.7 (2026-05-27)

Full Changelog: [v0.1.0-beta.6...v0.1.0-beta.7](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.6...v0.1.0-beta.7)

### Features

* **api:** api update ([cad4993](https://github.com/langchain-ai/langsmith-java/commit/cad499356e3a38d660814b7ceed92eafbcf2989d))
* **api:** api update ([84e287c](https://github.com/langchain-ai/langsmith-java/commit/84e287ca9be34e45b80fd0d33c3ebc1dd1ca0f32))
* **api:** api update ([ce44c3b](https://github.com/langchain-ai/langsmith-java/commit/ce44c3b540624598c9152b8d1d469bb28ec5c67e))
* **api:** api update ([81f7b39](https://github.com/langchain-ai/langsmith-java/commit/81f7b3937992f117bc573e968e9d5988c5bb5399))
* **api:** api update ([3d0c992](https://github.com/langchain-ai/langsmith-java/commit/3d0c992f4c4772d5a3e294ebeba2b28a641b21ed))
* **api:** api update ([b991c00](https://github.com/langchain-ai/langsmith-java/commit/b991c00c14ee68cffd2df17c6d6bdbc6c780cfd1))
* **api:** api update ([104d3c6](https://github.com/langchain-ai/langsmith-java/commit/104d3c65623d66f24f90589df3ee04586fa8d913))
* **api:** api update ([e01a424](https://github.com/langchain-ai/langsmith-java/commit/e01a42416bef9d17a897900e70cbef70e13ad552))
* **api:** api update ([e1443b6](https://github.com/langchain-ai/langsmith-java/commit/e1443b69ab955cbdcee618449f11bc3cdd41add4))
* **api:** api update ([9deafad](https://github.com/langchain-ai/langsmith-java/commit/9deafade612c0e7c163bf13fae4c2d27751122be))
* **api:** api update ([7e7c479](https://github.com/langchain-ai/langsmith-java/commit/7e7c479912229f27ae96878f2e939971b5fff829))
* **api:** api update ([b5a3200](https://github.com/langchain-ai/langsmith-java/commit/b5a32009fc34eb5a04d70205c19bf973414d800f))
* **api:** api update ([3ab0c6c](https://github.com/langchain-ai/langsmith-java/commit/3ab0c6c5482c2378fc1d2a2b8657248ec218a501))
* **client:** support proxy authentication ([d9e3ab5](https://github.com/langchain-ai/langsmith-java/commit/d9e3ab5b34a8fc2321fb1f9f86910517ec30dbdb))
* **sdk:** add hub directories endpoints to Stainless config ([b3dbb81](https://github.com/langchain-ai/langsmith-java/commit/b3dbb81bd63f8b21fce99d345cf9c73345626451))


### Bug Fixes

* **go:** avoid panic when http.DefaultTransport is wrapped ([aba9578](https://github.com/langchain-ai/langsmith-java/commit/aba9578496866a723d85540da2d9f9bc6418027a))
* **go:** avoid panic when http.DefaultTransport is wrapped ([9ea7653](https://github.com/langchain-ai/langsmith-java/commit/9ea76536a054185cbfdad5ddad7036b2e5d46137))
* restore dokka-javadoc plugin application to subprojects ([#157](https://github.com/langchain-ai/langsmith-java/issues/157)) ([1df1c4a](https://github.com/langchain-ai/langsmith-java/commit/1df1c4aacd6c3cc9477576403a1da641bd20302d))


### Performance Improvements

* **client:** create one json mapper ([e68229b](https://github.com/langchain-ai/langsmith-java/commit/e68229b7009315bf60149df92e4af5f0b083c012))


### Chores

* **internal:** codegen related update ([5e551de](https://github.com/langchain-ai/langsmith-java/commit/5e551de99e03fb34a737f3fcac3ee6a08fab8863))
* **internal:** renormalize gradlew.bat line endings ([4738606](https://github.com/langchain-ai/langsmith-java/commit/4738606db159ecc8ad5088714e3100c0e7972f52))
* remove duplicated dokka setup ([b1af8d8](https://github.com/langchain-ai/langsmith-java/commit/b1af8d842d8aa3b1a47cb00ffa22d71134b0d883))


### Documentation

* clarify forwards compat behavior ([d4b4164](https://github.com/langchain-ai/langsmith-java/commit/d4b41649cb18523851c353c6a47b83b492e0c8e5))

## 0.1.0-beta.6 (2026-05-20)

Full Changelog: [v0.1.0-beta.5...v0.1.0-beta.6](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.5...v0.1.0-beta.6)

### Bug Fixes

* patch security alerts — OTel, Tomcat, Jetty, Logback, Spring, SnakeYAML ([#153](https://github.com/langchain-ai/langsmith-java/issues/153)) ([dfa5469](https://github.com/langchain-ai/langsmith-java/commit/dfa54697292c14a987320ba776b580ee25c58f94))
## 0.1.0-beta.5 (2026-05-13)

Full Changelog: [v0.1.0-beta.4...v0.1.0-beta.5](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.4...v0.1.0-beta.5)

### Features

* **sandbox:** make snapshot optional ([#152](https://github.com/langchain-ai/langsmith-java/issues/152)) ([5849b16](https://github.com/langchain-ai/langsmith-java/commit/5849b1695ec4504460205c80cabf8d443fd8a5f0))


### Chores

* **deps:** bump actions/github-script from 8 to 9 ([#144](https://github.com/langchain-ai/langsmith-java/issues/144)) ([c3f8fbd](https://github.com/langchain-ai/langsmith-java/commit/c3f8fbd5449fb5f52529166fd9b2db5eb8dbe24a))
* **deps:** bump gradle/actions ([#143](https://github.com/langchain-ai/langsmith-java/issues/143)) ([fd8a8ae](https://github.com/langchain-ai/langsmith-java/commit/fd8a8aef399ba3784c6d459c758e7a06f6ee5e98))
* **deps:** bump the minor-and-patch group across 1 directory with 3 updates ([#145](https://github.com/langchain-ai/langsmith-java/issues/145)) ([c4a883d](https://github.com/langchain-ai/langsmith-java/commit/c4a883dfd2e89373180f88c7149c13ef426996ee))

## 0.1.0-beta.4 (2026-05-04)

Full Changelog: [v0.1.0-beta.3...v0.1.0-beta.4](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.3...v0.1.0-beta.4)

### Features

* **api:** api update ([4dc8a79](https://github.com/langchain-ai/langsmith-java/commit/4dc8a7912f8b1b449ad65c24bdf74b667dde30f4))

## 0.1.0-beta.3 (2026-05-01)

Full Changelog: [v0.1.0-beta.2...v0.1.0-beta.3](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.2...v0.1.0-beta.3)

## 0.1.0-beta.2 (2026-04-30)

Full Changelog: [v0.1.0-beta.1...v0.1.0-beta.2](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.1...v0.1.0-beta.2)

### Bug Fixes

* Fix another build issue ([#141](https://github.com/langchain-ai/langsmith-java/issues/141)) ([46baa8a](https://github.com/langchain-ai/langsmith-java/commit/46baa8a73e2770e190966d237996135b7fb6b0a3))

## 0.1.0-beta.1 (2026-04-30)

Full Changelog: [v0.1.0-beta.0...v0.1.0-beta.1](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-beta.0...v0.1.0-beta.1)

### Chores

* Fix build ([#139](https://github.com/langchain-ai/langsmith-java/issues/139)) ([cbaa348](https://github.com/langchain-ai/langsmith-java/commit/cbaa3480cd21c2f90a0056a575e977af1bf906b6))

## 0.1.0-beta.0 (2026-04-30)

Full Changelog: [v0.1.0-alpha.28...v0.1.0-beta.0](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.28...v0.1.0-beta.0)

### Features

* Add autobatch tracing mode ([#134](https://github.com/langchain-ai/langsmith-java/issues/134)) ([230959e](https://github.com/langchain-ai/langsmith-java/commit/230959e124ec705648c4cd1e48da915d945154b8))
* Add multipart batching ([#138](https://github.com/langchain-ai/langsmith-java/issues/138)) ([288221c](https://github.com/langchain-ai/langsmith-java/commit/288221c44835d472eb9f0ff59d1f22d0ec150ccb))
* Add zstd compression to runs service ([#136](https://github.com/langchain-ai/langsmith-java/issues/136)) ([e412191](https://github.com/langchain-ai/langsmith-java/commit/e4121913a5d5a8a6de2a16e272925c947694e7c0))
* **api:** add workspaces ([cc88cdf](https://github.com/langchain-ai/langsmith-java/commit/cc88cdf706b9f2ff7a1e66e00273af027c60f203))
* **api:** api update ([c3252b8](https://github.com/langchain-ai/langsmith-java/commit/c3252b8becd6ee89c95dc6ae39bf701d76629e18))
* **api:** api update ([af1ba52](https://github.com/langchain-ai/langsmith-java/commit/af1ba5242ec894847e0dc007674681858cb37a42))
* **api:** api update ([e1cca2b](https://github.com/langchain-ai/langsmith-java/commit/e1cca2b004858451074865be8b9fb4e532f2f5f5))
* **api:** api update ([fd1fc58](https://github.com/langchain-ai/langsmith-java/commit/fd1fc5830a739a88c221e682d1520612c0e45e66))
* **api:** api update ([b487509](https://github.com/langchain-ai/langsmith-java/commit/b4875093d10d752fcc8c3757e33d6c2bbe334c15))
* **api:** api update ([0758583](https://github.com/langchain-ai/langsmith-java/commit/0758583e5cc42b465c662a2897fff92a6fd61394))
* **api:** api update ([1310303](https://github.com/langchain-ai/langsmith-java/commit/131030331c0bab2568498a2bff96112f0fe46fee))
* **api:** manual updates ([0be4215](https://github.com/langchain-ai/langsmith-java/commit/0be4215e63ce63ee562ce1c48b001a6848cce704))
* **api:** manual updates ([f35b312](https://github.com/langchain-ai/langsmith-java/commit/f35b31249d59265e74d6d33f4e3298fe416757ae))
* **api:** sandbox apis ([bd21a1d](https://github.com/langchain-ai/langsmith-java/commit/bd21a1df96b708ac04712aaed7ef1a95505cf1f1))
* **evaluators:** add list evaluators (GET /api/v1/runs/rules) ([be32489](https://github.com/langchain-ai/langsmith-java/commit/be324893c09e4ab6e2176dda1d2f6a6cf15413e6))
* Make autobatch queue denote batches by payload size, add aggregation delay ([#137](https://github.com/langchain-ai/langsmith-java/issues/137)) ([2fb72ae](https://github.com/langchain-ai/langsmith-java/commit/2fb72ae9681964dd2e798642d88ded506c8189b5))
* Merge enqueued posts and patches to optimize batching ([#135](https://github.com/langchain-ai/langsmith-java/issues/135)) ([d65e301](https://github.com/langchain-ai/langsmith-java/commit/d65e3019910bb077ea59056aa37c9d0ef30bfb1a))
* support setting headers via env ([567af0c](https://github.com/langchain-ai/langsmith-java/commit/567af0c1eba8bf2dc6648529c11260f36e586bd3))


### Chores

* **deps:** bump the minor-and-patch group across 1 directory with 5 updates ([#123](https://github.com/langchain-ai/langsmith-java/issues/123)) ([1f88790](https://github.com/langchain-ai/langsmith-java/commit/1f887908d8d851dc641905b7beb8cf4f7cf935b1))

## 0.1.0-alpha.28 (2026-04-14)

Full Changelog: [v0.1.0-alpha.27...v0.1.0-alpha.28](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.27...v0.1.0-alpha.28)

### Features

* **api:** api update ([35484cf](https://github.com/langchain-ai/langsmith-java/commit/35484cf9b1f1ed6642ef857d3fb4aefdb37ae369))

## 0.1.0-alpha.27 (2026-04-14)

Full Changelog: [v0.1.0-alpha.26...v0.1.0-alpha.27](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.26...v0.1.0-alpha.27)

## 0.1.0-alpha.26 (2026-04-13)

Full Changelog: [v0.1.0-alpha.25...v0.1.0-alpha.26](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.25...v0.1.0-alpha.26)

### Features

* Allow manually specifying parent run tree in traceable config ([#126](https://github.com/langchain-ai/langsmith-java/issues/126)) ([a1409fb](https://github.com/langchain-ai/langsmith-java/commit/a1409fb0d7c0319d4129daea5300578e4371a858))
* **api:** api update ([8198ce7](https://github.com/langchain-ai/langsmith-java/commit/8198ce7001d0656bcb4807331d385b0eb8b81a75))
* **api:** api update ([286a62f](https://github.com/langchain-ai/langsmith-java/commit/286a62fba8b5bac8105c71dc52b4a36a37012eae))


### Chores

* **deps:** bump gradle-wrapper from 8.12 to 9.4.1 ([#124](https://github.com/langchain-ai/langsmith-java/issues/124)) ([78b7db0](https://github.com/langchain-ai/langsmith-java/commit/78b7db0e1f08c6de8c12af504dd098cf7c958faa))
* **deps:** bump gradle/actions ([#121](https://github.com/langchain-ai/langsmith-java/issues/121)) ([e3ca5d7](https://github.com/langchain-ai/langsmith-java/commit/e3ca5d7b712f92ce72586bfd7be208c73cec332f))
* **deps:** bump gradle/gradle-build-action ([#122](https://github.com/langchain-ai/langsmith-java/issues/122)) ([d91305f](https://github.com/langchain-ai/langsmith-java/commit/d91305f9157b8d73dfaf8a925c7b2b0e5743f4b2))


### Documentation

* improve examples ([1556365](https://github.com/langchain-ai/langsmith-java/commit/1556365dd6c04f3290b9a836b3c28c09056be5ad))

## 0.1.0-alpha.25 (2026-03-31)

Full Changelog: [v0.1.0-alpha.24...v0.1.0-alpha.25](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.24...v0.1.0-alpha.25)

### Features

* Add `traceable` function wrapper for LangSmith tracing ([#101](https://github.com/langchain-ai/langsmith-java/issues/101)) ([f3bf340](https://github.com/langchain-ai/langsmith-java/commit/f3bf3404fe56be9801806ea44f283eb586d96ce8))
* Adds package version resource to build ([#100](https://github.com/langchain-ai/langsmith-java/issues/100)) ([31cc003](https://github.com/langchain-ai/langsmith-java/commit/31cc0037be79a336cd86f6d53c7093f6c3fb7034))
* Adds processInputs and processOutputs to traceable ([#113](https://github.com/langchain-ai/langsmith-java/issues/113)) ([ee2991f](https://github.com/langchain-ai/langsmith-java/commit/ee2991f830703f29b3d0eddfd621109362a465e5))
* Adds streaming support for wrapOpenAI ([#118](https://github.com/langchain-ai/langsmith-java/issues/118)) ([aae9d2c](https://github.com/langchain-ai/langsmith-java/commit/aae9d2c0dc7f7dae40960113154d9ddff3bd0e06))
* Adds support for tracing streams with traceable ([#117](https://github.com/langchain-ai/langsmith-java/issues/117)) ([0217521](https://github.com/langchain-ai/langsmith-java/commit/0217521b852c70dba4795b145b3eb7b16fd2d10f))
* **api:** api update ([9182ef8](https://github.com/langchain-ai/langsmith-java/commit/9182ef84e304c602899c73b6865473d3ade4953f))
* **api:** api update ([0c91488](https://github.com/langchain-ai/langsmith-java/commit/0c914884473e1de2877708cd92db30fdc8fc10aa))
* **api:** api update ([efa16fc](https://github.com/langchain-ai/langsmith-java/commit/efa16fcb5974fbd5500714936cb52a6e930a6181))
* **api:** api update ([979e8af](https://github.com/langchain-ai/langsmith-java/commit/979e8af2b6f01444bcea33e1e09d1acbc986a6be))
* **api:** api update ([cd9f555](https://github.com/langchain-ai/langsmith-java/commit/cd9f555e525172d5ba0bcb0cd033dc045a9026bd))
* **api:** api update ([af93e09](https://github.com/langchain-ai/langsmith-java/commit/af93e09dc9dd8597454b2a02b1ed37de4e71fde4))
* **api:** manual updates ([493d5e9](https://github.com/langchain-ai/langsmith-java/commit/493d5e9b2844ff160598b87602c9f91733722fe4))
* Rework wrapOpenAI ([#114](https://github.com/langchain-ai/langsmith-java/issues/114)) ([63e0bdc](https://github.com/langchain-ai/langsmith-java/commit/63e0bdc5c893185399065c2c602ed0d5c46bbc68))


### Bug Fixes

* Fix format detection when pulling legacy prompts ([#115](https://github.com/langchain-ai/langsmith-java/issues/115)) ([ea6c3d2](https://github.com/langchain-ai/langsmith-java/commit/ea6c3d29d7c726b7b8455e6e93ec3322330ea5e7))
* patch security alerts — bump Jackson and constrain vulnerable transitive deps ([#119](https://github.com/langchain-ai/langsmith-java/issues/119)) ([dfe092c](https://github.com/langchain-ai/langsmith-java/commit/dfe092c51ab27c3131b81785321664a75d584764))


### Chores

* **deps:** bump gradle/actions from 5 to 6 in the all-actions group ([#99](https://github.com/langchain-ai/langsmith-java/issues/99)) ([4ba75e7](https://github.com/langchain-ai/langsmith-java/commit/4ba75e7776499833eddb1959b194b71eb847840f))
* fix dependabot.yml posture issues ([#105](https://github.com/langchain-ai/langsmith-java/issues/105)) ([a0e5441](https://github.com/langchain-ai/langsmith-java/commit/a0e544170d0c62e340a6250c32b6b521f818eaa4))

## 0.1.0-alpha.24 (2026-03-25)

Full Changelog: [v0.1.0-alpha.23...v0.1.0-alpha.24](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.23...v0.1.0-alpha.24)

### Features

* **api:** api update ([8e94d9d](https://github.com/langchain-ai/langsmith-java/commit/8e94d9dc65dfacd3f238e88631623a1338edec2e))
* **api:** api update ([3288052](https://github.com/langchain-ai/langsmith-java/commit/32880529fe17d465d20ee922894a9e1af3351edd))
* **api:** api update ([a4e3e5c](https://github.com/langchain-ai/langsmith-java/commit/a4e3e5cb858e66a9409ac162f04660c514cc24df))
* **api:** api update ([ff16250](https://github.com/langchain-ai/langsmith-java/commit/ff162506f81ad1616567c9119ded36c1a344c774))
* **api:** api update ([ef7c7a7](https://github.com/langchain-ai/langsmith-java/commit/ef7c7a798786b073e403d994ee2a9367d4db59ee))
* **api:** api update ([643c7b1](https://github.com/langchain-ai/langsmith-java/commit/643c7b121acd874a72c36e80fbd6d8d4aa772319))
* **api:** api update ([4b9c97d](https://github.com/langchain-ai/langsmith-java/commit/4b9c97d873492f919885fc1e394d1819fbedd09a))
* **api:** api update ([ea4e843](https://github.com/langchain-ai/langsmith-java/commit/ea4e843eea1709113fd259659c2cc85fd6317fa5))
* **api:** api update ([74d2131](https://github.com/langchain-ai/langsmith-java/commit/74d213181b7a2398fa8852235de5a1123ff0a7fe))
* **api:** api update ([2708533](https://github.com/langchain-ai/langsmith-java/commit/27085335b36f0ecb249a3bd079f96d8d9fad6c1f))
* **api:** api update ([8f48677](https://github.com/langchain-ai/langsmith-java/commit/8f48677e5ca0dfd9c9e9bc248c204863f233542a))
* **api:** api update ([c11821f](https://github.com/langchain-ai/langsmith-java/commit/c11821f56ba08939568332468a1e9376c78e6372))
* **api:** api update ([44fe8b3](https://github.com/langchain-ai/langsmith-java/commit/44fe8b31986af7ae7ac489c0a59335afb8021f9f))
* **api:** api update ([d11c759](https://github.com/langchain-ai/langsmith-java/commit/d11c759b1cf0d360f07aa0807f554c36f3262b14))
* **api:** manual updates ([09f1302](https://github.com/langchain-ai/langsmith-java/commit/09f1302329d0fcd9082bc52b2381271aabd71bab))
* **api:** manual updates ([dbed70a](https://github.com/langchain-ai/langsmith-java/commit/dbed70af760f0e807626650a2a7d6ecb8d30f0ad))
* **api:** manual updates ([48e2ca2](https://github.com/langchain-ai/langsmith-java/commit/48e2ca294bd412398290777db3ef14655ed47b1c))
* **api:** manual updates ([d8ac870](https://github.com/langchain-ai/langsmith-java/commit/d8ac87089db42004a53e880f419dcf6749c60817))
* **api:** manual updates ([bdb35f0](https://github.com/langchain-ai/langsmith-java/commit/bdb35f01f6374860fe6fa3c83f6f102f22590b23))


### Bug Fixes

* **client:** allow updating header/query affecting fields in `toBuilder()` ([5069881](https://github.com/langchain-ai/langsmith-java/commit/5069881aebcffc8ea2058de667a7af33efc15ec3))
* **client:** incorrect `Retry-After` parsing ([b607264](https://github.com/langchain-ai/langsmith-java/commit/b607264e2c7e10374f5d79d922c6850208b6f839))
* fix streaming in java sdk ([#95](https://github.com/langchain-ai/langsmith-java/issues/95)) ([76da93f](https://github.com/langchain-ai/langsmith-java/commit/76da93f2c0c3a0466feee196243a214e8642b303))


### Chores

* align user agent format ([#96](https://github.com/langchain-ai/langsmith-java/issues/96)) ([5cf06d6](https://github.com/langchain-ai/langsmith-java/commit/5cf06d612963f01b49d6f62117226d948e004046))
* **ci:** skip lint on metadata-only changes ([4c1197c](https://github.com/langchain-ai/langsmith-java/commit/4c1197ce483f317defed85f81d3ec3f5053f68d3))
* **ci:** skip uploading artifacts on stainless-internal branches ([c994122](https://github.com/langchain-ai/langsmith-java/commit/c994122d8c4eea78bb8a942b0ed1db58e6338e1e))
* **deps:** bump the all-actions group with 5 updates ([#92](https://github.com/langchain-ai/langsmith-java/issues/92)) ([3a1a72f](https://github.com/langchain-ai/langsmith-java/commit/3a1a72f5595393a437a8ddf1acc69bb44529b0e8))
* drop apache dependency ([75ca9d7](https://github.com/langchain-ai/langsmith-java/commit/75ca9d71b49bad02bdbd66141f693204b296a9ec))
* **internal:** bump ktfmt ([d9a4a39](https://github.com/langchain-ai/langsmith-java/commit/d9a4a396ad92c9f33c5922dabc00a8ba2451199b))
* **internal:** bump palantir-java-format ([576ebd2](https://github.com/langchain-ai/langsmith-java/commit/576ebd2a02613c632dd1e00ba9c606df99de8f37))
* **internal:** codegen related update ([29d55b0](https://github.com/langchain-ai/langsmith-java/commit/29d55b0ee9f40c2d327f1c08a714ccd9cad1384b))
* **internal:** expand imports ([4c7542f](https://github.com/langchain-ai/langsmith-java/commit/4c7542f4525b43d8fc2adcd7d084a080581b5c48))
* **internal:** tweak CI branches ([b7cecc1](https://github.com/langchain-ai/langsmith-java/commit/b7cecc1caa774426df72acd5734a2c29a96a3e60))
* **internal:** update gitignore ([d0df3fa](https://github.com/langchain-ai/langsmith-java/commit/d0df3fa13a923514d9d3c66d5d96b4fa1fea4a22))
* **internal:** update retry delay tests ([a9c7999](https://github.com/langchain-ai/langsmith-java/commit/a9c7999f55bc12c2d1bac268ce3a2ca5bbd58dc5))
* make `Properties` more resilient to `null` ([47c70f9](https://github.com/langchain-ai/langsmith-java/commit/47c70f91d5ec941fafc08a81baabf946602076c9))
* remove old test ([#97](https://github.com/langchain-ai/langsmith-java/issues/97)) ([79d708b](https://github.com/langchain-ai/langsmith-java/commit/79d708b935ba234c50d10980a7fef8ad12c58f61))
* update placeholder string ([be1baa7](https://github.com/langchain-ai/langsmith-java/commit/be1baa704ad8ebe899fbf8e4003f706fbc3d3f73))

## 0.1.0-alpha.23 (2026-02-20)

Full Changelog: [v0.1.0-alpha.22...v0.1.0-alpha.23](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.22...v0.1.0-alpha.23)

### Features

* **api:** api update ([9485112](https://github.com/langchain-ai/langsmith-java/commit/948511234707031e0e375ded4ed51cd142d0dae1))
* **api:** api update ([786edff](https://github.com/langchain-ai/langsmith-java/commit/786edfff5f8e200c20fb201d83daff8e0fe33b59))
* **api:** api update ([3a6c191](https://github.com/langchain-ai/langsmith-java/commit/3a6c1911a5127afe550cc6ff0cbc2182e7e9cce4))
* **api:** api update ([cd9f91d](https://github.com/langchain-ai/langsmith-java/commit/cd9f91d07e8e0c1c7d13f7a6a849856a9da19d90))
* **api:** api update ([b344828](https://github.com/langchain-ai/langsmith-java/commit/b3448285414b13fe8081c7b7eae023e033ad6ad2))
* **api:** api update ([2e0602a](https://github.com/langchain-ai/langsmith-java/commit/2e0602a9e218f3c9c435c7d1e254621d8f97f14b))
* **api:** api update ([3b1e4c6](https://github.com/langchain-ai/langsmith-java/commit/3b1e4c61e3b8ff44f0415aa808e6a7f550a7834b))
* **api:** api update ([703b77a](https://github.com/langchain-ai/langsmith-java/commit/703b77ac2c34ed600964d0c815b1fa759124756c))
* **api:** api update ([7d0f1d4](https://github.com/langchain-ai/langsmith-java/commit/7d0f1d4e07b0bd50a92947124e2bd1b83b840605))
* **api:** api update ([debadf0](https://github.com/langchain-ai/langsmith-java/commit/debadf0da6c073a569e1abea1c3b58fc8e33bcf4))
* **api:** api update ([9ebd84f](https://github.com/langchain-ai/langsmith-java/commit/9ebd84fe982b0a0304d1fcb7da168df0c97a043f))
* **api:** api update ([88bd850](https://github.com/langchain-ai/langsmith-java/commit/88bd85062b8c87a72f96d6fbac738963c1df562e))
* **api:** api update ([af7bf93](https://github.com/langchain-ai/langsmith-java/commit/af7bf93c5b285d509484c5f8cb838583dd0ed7e8))
* **api:** manual updates ([3f1d46e](https://github.com/langchain-ai/langsmith-java/commit/3f1d46e06a3616cb5fa22f3f89d13a0ff871c6c3))
* **api:** manual updates ([2ac51c9](https://github.com/langchain-ai/langsmith-java/commit/2ac51c9075348a4fd8e38dace4911d8a6bee2000))
* **api:** manual updates ([187c87f](https://github.com/langchain-ai/langsmith-java/commit/187c87f96a08b4c197b37232081c38797b8d59cc))
* **api:** manual updates ([5e0db72](https://github.com/langchain-ai/langsmith-java/commit/5e0db72d55d10c512dc0b0d4997968d2382dc32d))
* **api:** manual updates ([6bc9970](https://github.com/langchain-ai/langsmith-java/commit/6bc9970850b2ce9206eefa770c9e4e8164487745))
* **client:** add connection pooling option ([9acbf93](https://github.com/langchain-ai/langsmith-java/commit/9acbf9334972d4ff5d00caa346e3907ded7d3a72))
* **client:** add more convenience service method overloads ([fba86c8](https://github.com/langchain-ai/langsmith-java/commit/fba86c83fdbe3ad353ec9a5db065464ac0928e55))


### Chores

* **api:** minor updates ([5561ef0](https://github.com/langchain-ai/langsmith-java/commit/5561ef0a24492e78eab34609a48da09aa37496a1))
* **ci:** upgrade `actions/github-script` ([f758afb](https://github.com/langchain-ai/langsmith-java/commit/f758afb6d78e7ac01b085403f89ec33dbb0caa6c))
* **internal:** allow passing args to `./scripts/test` ([206af30](https://github.com/langchain-ai/langsmith-java/commit/206af3009b966f77ad4aec77a975b38ebafbbbde))
* **internal:** make `OkHttp` constructor internal ([b55c1e8](https://github.com/langchain-ai/langsmith-java/commit/b55c1e8e15bbb1c370ab4d8b4713d37965b2f4db))
* **internal:** remove mock server code ([f72c72d](https://github.com/langchain-ai/langsmith-java/commit/f72c72d36f8c390bfbcbd14cdf25cf25d8131a7f))
* **internal:** update `TestServerExtension` comment ([c4956f5](https://github.com/langchain-ai/langsmith-java/commit/c4956f59bae794a6da689eb891ed329ad6bac082))
* **internal:** upgrade AssertJ ([2535a3a](https://github.com/langchain-ai/langsmith-java/commit/2535a3ab58df98b740bee627f7fecd0f88adb05c))
* refactor ([#90](https://github.com/langchain-ai/langsmith-java/issues/90)) ([1902c22](https://github.com/langchain-ai/langsmith-java/commit/1902c228ddd2b4ddcc5b741bf7c67f250ae9da06))
* update mock server docs ([1704b40](https://github.com/langchain-ai/langsmith-java/commit/1704b408f7fe5af7ee8fa322f037a37749e22d05))

## 0.1.0-alpha.22 (2026-01-23)

Full Changelog: [v0.1.0-alpha.21...v0.1.0-alpha.22](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.21...v0.1.0-alpha.22)

### Features

* **api:** api update ([5fe36e6](https://github.com/langchain-ai/langsmith-java/commit/5fe36e66be0d8a4118d631794c5f70f443c88dac))
* **client:** send `X-Stainless-Kotlin-Version` header ([748e689](https://github.com/langchain-ai/langsmith-java/commit/748e6890d3560b3f373aa07031bc8b2e6fa288f8))


### Bug Fixes

* **client:** disallow coercion from float to int ([bc01e05](https://github.com/langchain-ai/langsmith-java/commit/bc01e05032fb90f0318bde2107978ccf93eaa330))
* **client:** fully respect max retries ([07ba637](https://github.com/langchain-ai/langsmith-java/commit/07ba63741949f3e159314c5556902e7a3fb93def))
* **client:** preserve time zone in lenient date-time parsing ([498395e](https://github.com/langchain-ai/langsmith-java/commit/498395ea719057dd6d5bbef7f38fc1206ffc6d04))
* **client:** send retry count header for max retries 0 ([07ba637](https://github.com/langchain-ai/langsmith-java/commit/07ba63741949f3e159314c5556902e7a3fb93def))
* date time deserialization leniency ([ac7a559](https://github.com/langchain-ai/langsmith-java/commit/ac7a559ad9704bac385a49c724b0d86704d0da4f))
* deserialization order ([71f380d](https://github.com/langchain-ai/langsmith-java/commit/71f380d5b09e54f6a0f0d2b703c2e3e2cc4e4766))


### Chores

* **ci:** upgrade `actions/setup-java` ([ee1ed58](https://github.com/langchain-ai/langsmith-java/commit/ee1ed58ada45c071662c61e700b473ee471660a1))
* **internal:** clean up maven repo artifact script and add html documentation to repo root ([85d8771](https://github.com/langchain-ai/langsmith-java/commit/85d877129ea7e78b889b4d28f6ea06bcefacfce1))
* **internal:** correct cache invalidation for `SKIP_MOCK_TESTS` ([1cd0cf2](https://github.com/langchain-ai/langsmith-java/commit/1cd0cf2d27d3c87c6196d1492a6c6a8b3562ba49))
* **internal:** depend on packages directly in example ([07ba637](https://github.com/langchain-ai/langsmith-java/commit/07ba63741949f3e159314c5556902e7a3fb93def))
* **internal:** improve maven repo docs ([d928145](https://github.com/langchain-ai/langsmith-java/commit/d92814500d00759eb188ab19bfc036b90022c782))
* **internal:** update `actions/checkout` version ([70785ca](https://github.com/langchain-ai/langsmith-java/commit/70785ca2b98445faebb66ef7a54223d5b3ea9e31))
* **internal:** update maven repo doc to include authentication ([2900175](https://github.com/langchain-ai/langsmith-java/commit/29001754d9b523a9bdb76a7c9650991284fbb761))
* test on Jackson 2.14.0 to avoid encountering FasterXML/jackson-databind[#3240](https://github.com/langchain-ai/langsmith-java/issues/3240) in tests ([ac7a559](https://github.com/langchain-ai/langsmith-java/commit/ac7a559ad9704bac385a49c724b0d86704d0da4f))


### Documentation

* add comment for arbitrary value fields ([642227b](https://github.com/langchain-ai/langsmith-java/commit/642227ba6b07a16d3f3287f585077afbc2684573))

## 0.1.0-alpha.21 (2026-01-14)

Full Changelog: [v0.1.0-alpha.20...v0.1.0-alpha.21](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.20...v0.1.0-alpha.21)

### Features

* **api:** api update ([d5e92e1](https://github.com/langchain-ai/langsmith-java/commit/d5e92e102d1dd770ae1205dc52d5d7f0a0692dcb))
* **api:** api update ([591546c](https://github.com/langchain-ai/langsmith-java/commit/591546c935e7e10e9521310870af83c8bd67ebd4))
* **api:** api update ([440ea8a](https://github.com/langchain-ai/langsmith-java/commit/440ea8abf0a22148c636f06f5a4c778e20b947e9))
* **api:** manual updates ([ee36c44](https://github.com/langchain-ai/langsmith-java/commit/ee36c44834da0d371168b876b7f9619c281f749e))


### Chores

* **internal:** support uploading Maven repo artifacts to stainless package server ([d1b01b9](https://github.com/langchain-ai/langsmith-java/commit/d1b01b9073fc2db7643fa07de2d421088218f4a3))

## 0.1.0-alpha.20 (2026-01-12)

Full Changelog: [v0.1.0-alpha.19...v0.1.0-alpha.20](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.19...v0.1.0-alpha.20)

### Features

* **api:** api update ([4b197f0](https://github.com/langchain-ai/langsmith-java/commit/4b197f03e8a2d7658d2e268d854114398429f7a9))
* **api:** api update ([5703f0f](https://github.com/langchain-ai/langsmith-java/commit/5703f0f838d16543a4c518dc108065d4e72e58b6))
* **api:** api update ([e2e98b7](https://github.com/langchain-ai/langsmith-java/commit/e2e98b7e9ab23ea0298e79cfc38a49797db0e978))
* **api:** api update ([96a6948](https://github.com/langchain-ai/langsmith-java/commit/96a69483bf3e39b21a65dfb1af1eea6914939dfa))
* **api:** api update ([8895f35](https://github.com/langchain-ai/langsmith-java/commit/8895f3571aafdffce373dac1052a4f26fd38347d))
* **api:** api update ([9c66288](https://github.com/langchain-ai/langsmith-java/commit/9c66288568aceb6d7b77b8742dc34e132c122b66))
* **api:** api update ([f73c866](https://github.com/langchain-ai/langsmith-java/commit/f73c86620f221064be73d86d9ce540f4e8aeb5c6))
* **client:** add `HttpRequest#url()` method ([7c51e6a](https://github.com/langchain-ai/langsmith-java/commit/7c51e6a7139f20c181bc4349c247da8aaa151a89))
* **client:** allow configuring dispatcher executor service ([4a50a22](https://github.com/langchain-ai/langsmith-java/commit/4a50a22f62527d90e5584b9c805b34cfa8c0a7c8))

## 0.1.0-alpha.19 (2025-12-10)

Full Changelog: [v0.1.0-alpha.18...v0.1.0-alpha.19](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.18...v0.1.0-alpha.19)

### Features

* **api:** api update ([c0d8bec](https://github.com/langchain-ai/langsmith-java/commit/c0d8bec69c14c9300a39737092b4a29210d4df59))
* **api:** api update ([9a9d362](https://github.com/langchain-ai/langsmith-java/commit/9a9d362b6e509abc8257c4ff8d5f11911f3ca4c0))
* **api:** api update ([e27bc6f](https://github.com/langchain-ai/langsmith-java/commit/e27bc6fd053032d0597a5dc4f4d636bada559748))
* **api:** api update ([ae353d7](https://github.com/langchain-ai/langsmith-java/commit/ae353d775aa03a2f820c9d065f79528401963c2c))
* **api:** api update ([fdb6021](https://github.com/langchain-ai/langsmith-java/commit/fdb6021eb3de21d7e3930dfe9f99a943100118b2))
* **api:** api update ([da999c0](https://github.com/langchain-ai/langsmith-java/commit/da999c02267725a5d5c4fdbf17f9482ad5df638e))
* **api:** api update ([daa7b07](https://github.com/langchain-ai/langsmith-java/commit/daa7b07fa755ad0d1feb6f6b3370c3bb5ff3c049))
* **api:** api update ([4985a65](https://github.com/langchain-ai/langsmith-java/commit/4985a651acb592b38f4d94afda202a4ecddb6be2))
* **api:** manual updates ([9ff3976](https://github.com/langchain-ai/langsmith-java/commit/9ff39760388f6cf4e68945ce536a0dd92d4f84bf))
* **api:** manual updates ([aa705c4](https://github.com/langchain-ai/langsmith-java/commit/aa705c489b4a64d2815c5ceacde5161c7518afac))


### Bug Fixes

* **client:** cancel okhttp call when future cancelled ([89ab779](https://github.com/langchain-ai/langsmith-java/commit/89ab7791a8e27347610bbecea44867c5b991073b))
* fix trace input and output ([#83](https://github.com/langchain-ai/langsmith-java/issues/83)) ([7a64410](https://github.com/langchain-ai/langsmith-java/commit/7a644105f69db9d10064ba38c18ee294fc62f360))


### Chores

* **api:** delete index methods ([7e90f5f](https://github.com/langchain-ai/langsmith-java/commit/7e90f5f70e263458f594ce92ae9a7b1a29e81f85))


### Documentation

* remove `$` for better copy-pasteabality ([4163726](https://github.com/langchain-ai/langsmith-java/commit/4163726d6d496289f025006b9a03363caeb879c7))

## 0.1.0-alpha.18 (2025-12-09)

Full Changelog: [v0.1.0-alpha.17...v0.1.0-alpha.18](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.17...v0.1.0-alpha.18)

### Features

* **api:** add go target ([ff3556a](https://github.com/langchain-ai/langsmith-java/commit/ff3556a80ff2fc128c17d06cc78b366e27865239))
* **api:** api update ([9a1ad24](https://github.com/langchain-ai/langsmith-java/commit/9a1ad247305770017095b760fa59c49883f6d204))
* **api:** change paginated retrieve methods to list ([229ed3e](https://github.com/langchain-ai/langsmith-java/commit/229ed3e0214e1d73cd81e05e118f5f6c7be670a7))
* **api:** pagination ([bd22dc6](https://github.com/langchain-ai/langsmith-java/commit/bd22dc6238f748edb0f0f70214f1a60b9087b525))
* **api:** pagination read me ([eccc183](https://github.com/langchain-ai/langsmith-java/commit/eccc183d0ec53b8b06122598daadafd707e28be3))
* **api:** readme example - change REPLACE_ME session_id to uuid ([a12609a](https://github.com/langchain-ai/langsmith-java/commit/a12609a69ae1d7d45a75f3032c74dc8a16c49242))
* method counter in ci ([8bb864e](https://github.com/langchain-ai/langsmith-java/commit/8bb864eaeccd46cb8153836e7b25ccfb1ba79838))


### Bug Fixes

* formatting error in record experiment example ([#81](https://github.com/langchain-ai/langsmith-java/issues/81)) ([243e318](https://github.com/langchain-ai/langsmith-java/commit/243e318f8defffda4b4116a8e2728c75f341dea7))


### Chores

* **internal:** version bump ([dcfaf78](https://github.com/langchain-ai/langsmith-java/commit/dcfaf785e20ada8e5c967a324aa23c9aa008372c))

## 0.1.0-alpha.17 (2025-11-20)

Full Changelog: [v0.1.0-alpha.16...v0.1.0-alpha.17](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.16...v0.1.0-alpha.17)

### Chores

* Configure workflow for CodeQL ([f0b024d](https://github.com/langchain-ai/langsmith-java/commit/f0b024dde59c5aab9c1da151061342d2586fe882))

## 0.1.0-alpha.16 (2025-11-20)

Full Changelog: [v0.1.0-alpha.15...v0.1.0-alpha.16](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.15...v0.1.0-alpha.16)

### Chores

* Update runner to ubuntu-latest-l-oss for Sonatype Publish ([5597676](https://github.com/langchain-ai/langsmith-java/commit/5597676151b5bd30087dcca93ae13f0e69714a16))

## 0.1.0-alpha.15 (2025-11-20)

Full Changelog: [v0.1.0-alpha.14...v0.1.0-alpha.15](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.14...v0.1.0-alpha.15)

## 0.1.0-alpha.14 (2025-11-20)

Full Changelog: [v0.1.0-alpha.13...v0.1.0-alpha.14](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.13...v0.1.0-alpha.14)

### Chores

* Update support portal link ([6a36fa7](https://github.com/langchain-ai/langsmith-java/commit/6a36fa7802d64d0fa0e3dc8f7f4958c2d9763f6c))

## 0.1.0-alpha.13 (2025-11-20)

Full Changelog: [v0.1.0-alpha.12...v0.1.0-alpha.13](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.12...v0.1.0-alpha.13)

### Features

* **api:** add rate limiting ([51fa6d7](https://github.com/langchain-ai/langsmith-java/commit/51fa6d7ec24088d1f5e4f7d64afa8b84ec0f32e1))
* **api:** Update contact email ([20a193d](https://github.com/langchain-ai/langsmith-java/commit/20a193d472fb6ba20d990852e7d116b7d688e9cb))
* **api:** Update docs to https://docs.smith.langchain.com/ ([f741f44](https://github.com/langchain-ai/langsmith-java/commit/f741f4487be9e79a4062bcb4e25f8605c2b6159c))

## 0.1.0-alpha.12 (2025-11-19)

Full Changelog: [v0.1.0-alpha.11...v0.1.0-alpha.12](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.11...v0.1.0-alpha.12)

### Features

* **api:** Set targets.java.publish.docs: true ([aec9261](https://github.com/langchain-ai/langsmith-java/commit/aec9261033ddb4a438e0bd409e96c2cb0c056471))


### Chores

* Move runner to ubuntu-latest-l to allow dokka to complete javadoc building ([05a9c63](https://github.com/langchain-ai/langsmith-java/commit/05a9c630d30918370524825769f9779a5925e9a3))

## 0.1.0-alpha.11 (2025-11-19)

Full Changelog: [v0.1.0-alpha.10...v0.1.0-alpha.11](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.10...v0.1.0-alpha.11)

### Features

* **api:** manual updates ([ceb4b70](https://github.com/langchain-ai/langsmith-java/commit/ceb4b70fb237b062479a82a33fd573282bc78ddd))
* **api:** manual updates ([5a26524](https://github.com/langchain-ai/langsmith-java/commit/5a265242c4eff81d3643a734694552a7002601c9))
* **api:** manual updates ([67d1fe5](https://github.com/langchain-ai/langsmith-java/commit/67d1fe57ad07a4501cc28d02e120e2cfaa571795))
* **api:** manual updates ([d0fe06d](https://github.com/langchain-ai/langsmith-java/commit/d0fe06d96b20eeb85102be4a27c3c4ff12d3f8bd))


### Bug Fixes

* ls playground errors & commit builder class ([3a6084e](https://github.com/langchain-ai/langsmith-java/commit/3a6084e3eb070030f42d5e7f255559c39f0c5c18))


### Chores

* Update/simplify README leading example ([1357414](https://github.com/langchain-ai/langsmith-java/commit/1357414326b7ff316364ebcfa4f03c6f07327c8a))

## 0.1.0-alpha.10 (2025-11-17)

Full Changelog: [v0.1.0-alpha.9...v0.1.0-alpha.10](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.9...v0.1.0-alpha.10)

### Features

* **api:** api update ([09fe76d](https://github.com/langchain-ai/langsmith-java/commit/09fe76d418f4d0adff2539db4e76abd950e1b1ba))
* **api:** api update ([3800b92](https://github.com/langchain-ai/langsmith-java/commit/3800b92761f1e238c9f76e8df2cabaed186a4eca))
* **api:** api update ([df4d45b](https://github.com/langchain-ai/langsmith-java/commit/df4d45b2319a20eef3938a6c065423a8d458c7df))
* **api:** enable post /runs/batch ([38a4268](https://github.com/langchain-ai/langsmith-java/commit/38a4268c565bc27b59b0a7bd7145888c1f7e51af))
* **api:** manual updates ([8e76b0d](https://github.com/langchain-ai/langsmith-java/commit/8e76b0d513e52007da90b9c8482203481b1753f6))
* **api:** switch license to MIT ([fb7fc1f](https://github.com/langchain-ai/langsmith-java/commit/fb7fc1f29d4bdd6e0a6b8fb743af3cd195c08fcc))


### Bug Fixes

* **client:** multi-value header serialization ([c477835](https://github.com/langchain-ai/langsmith-java/commit/c477835e95825176bc659da0c0a42714863fb308))
* lint ([91f5b8e](https://github.com/langchain-ai/langsmith-java/commit/91f5b8e78493a421a1c60351c7a6ef556f47fdcb))


### Chores

* align env vars with other SDKs ([ba82822](https://github.com/langchain-ai/langsmith-java/commit/ba8282230cf48fa04b9277d41128909d9c18cbc4))
* combine otel examples ([a2074ab](https://github.com/langchain-ai/langsmith-java/commit/a2074ab7b1346d8a9f0ccfae947ebeaf3b7bab55))
* convert to kotlin ([875050c](https://github.com/langchain-ai/langsmith-java/commit/875050c7524511a14a82f4e741625aeea5fe50a9))


### Refactors

* ExperimentContext to use OpenTelemetry Context pattern ([def5492](https://github.com/langchain-ai/langsmith-java/commit/def549215491cb5cf46db9f132c902388865f536))
* migrate to SLF4J logging and Builder-only API ([02cc2f3](https://github.com/langchain-ai/langsmith-java/commit/02cc2f35a2e12446a1f0874ed0d3053f755b506d))

## 0.1.0-alpha.9 (2025-11-11)

Full Changelog: [v0.1.0-alpha.8...v0.1.0-alpha.9](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.8...v0.1.0-alpha.9)

### Features

* added otel ingestion examples and code ([19c2cf5](https://github.com/langchain-ai/langsmith-java/commit/19c2cf595acfa19196b3ecf8726b1e888d5f6a17))
* **api:** api update ([284d184](https://github.com/langchain-ai/langsmith-java/commit/284d1843164d9803354e56220f436264743ea76d))


### Bug Fixes

* added back the stdin build config ([866970e](https://github.com/langchain-ai/langsmith-java/commit/866970e8e06c575564bfb0f33bd2ab9197ff16f0))
* lint fix ([16f01c8](https://github.com/langchain-ai/langsmith-java/commit/16f01c8edb0fcac9ab71882842daee252ae4198d))
* lint fix ([cd244b3](https://github.com/langchain-ai/langsmith-java/commit/cd244b3fe9fcc55ec53b4a66e8113cba77932212))
* lint, build, test ([21969a6](https://github.com/langchain-ai/langsmith-java/commit/21969a61f9e31dbd3b75e372795bc5960139486c))

## 0.1.0-alpha.8 (2025-11-10)

Full Changelog: [v0.1.0-alpha.7...v0.1.0-alpha.8](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.7...v0.1.0-alpha.8)

### Features

* **api:** enable /api/v1/runs/query ([1967627](https://github.com/langchain-ai/langsmith-java/commit/1967627dd49bf1e4855c9b25a50ff8a40de65b61))
* **api:** enable /examples ([02d5b72](https://github.com/langchain-ai/langsmith-java/commit/02d5b724decd2cbbcc3e808f45b3fddbe3c6cce6))
* **api:** manual updates ([ff1d89a](https://github.com/langchain-ai/langsmith-java/commit/ff1d89a0bb9bbbf0096c8e75ca905a30a3e4324f))
* **api:** manual updates ([1c57a55](https://github.com/langchain-ai/langsmith-java/commit/1c57a55b2e0d0ead4bc48366478a933fb5e4c42c))


### Bug Fixes

* **api:** rename DataType to DatasetDataType ([494e91b](https://github.com/langchain-ai/langsmith-java/commit/494e91bba27677d2e19c70a96ee2cc69edf66539))
* DatasetDataType name ([1160c21](https://github.com/langchain-ai/langsmith-java/commit/1160c21dba6620792e25a83e6279583f5c1aed50))
* remove experiment_view_overrides ([43ffea3](https://github.com/langchain-ai/langsmith-java/commit/43ffea37a2b9051f136603dd8779d179439884e8))
* rename query param dataType to datatype ([9b596ec](https://github.com/langchain-ai/langsmith-java/commit/9b596ec763d1b3e93802a5579190a27c150944cd))

## 0.1.0-alpha.7 (2025-11-10)

Full Changelog: [v0.1.0-alpha.6...v0.1.0-alpha.7](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.6...v0.1.0-alpha.7)

### Features

* **api:** api update ([524a19f](https://github.com/langchain-ai/langsmith-java/commit/524a19f4de68c8936cd5995a90491061710f2a5e))
* **api:** manual updates ([9d61b1d](https://github.com/langchain-ai/langsmith-java/commit/9d61b1d041a599d547bb734f63cd8021ed3f6154))
* **api:** manual updates ([91e9267](https://github.com/langchain-ai/langsmith-java/commit/91e9267c8dc7291ab5263b98c86df6467ca08b07))
* **api:** manual updates ([5f71223](https://github.com/langchain-ai/langsmith-java/commit/5f71223bac2a797dd1da9d3aaa8d6e94f3f6c685))


### Chores

* Move LangSmith OTel Java wrappers PoC into SDK ([24680be](https://github.com/langchain-ai/langsmith-java/commit/24680beb2f50ab99332fb8fcd55ca6e50890e8d1))

## 0.1.0-alpha.6 (2025-11-07)

Full Changelog: [v0.1.0-alpha.5...v0.1.0-alpha.6](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.5...v0.1.0-alpha.6)

### Features

* **api:** api update ([3e0c4b8](https://github.com/langchain-ai/langsmith-java/commit/3e0c4b89d919ab48138fe8cc6dd3186fc543b1a1))
* **api:** manual updates ([3da5f28](https://github.com/langchain-ai/langsmith-java/commit/3da5f2870ce7a0aaab2bd8cd2363cdcbd3604fec))
* **api:** remove some endpoints ([b4e170d](https://github.com/langchain-ai/langsmith-java/commit/b4e170da648e42bcd936f315c21b7ca0739277a1))
* **api:** removing methods ([a5dc27e](https://github.com/langchain-ai/langsmith-java/commit/a5dc27ed22ec46dcfaa708318ba41bedb70742b2))


### Chores

* revert from SH to public GH runner ([0d00830](https://github.com/langchain-ai/langsmith-java/commit/0d00830db9c921154d9613b1a09e4324fe2a3795))

## 0.1.0-alpha.5 (2025-11-07)

Full Changelog: [v0.1.0-alpha.4...v0.1.0-alpha.5](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.4...v0.1.0-alpha.5)

### Bug Fixes

* **api:** ignore /api/v1/runs/stats ([77433e6](https://github.com/langchain-ai/langsmith-java/commit/77433e67052b14b77d4f87dd3f2bf85d43625217))

## 0.1.0-alpha.4 (2025-11-06)

Full Changelog: [v0.1.0-alpha.3...v0.1.0-alpha.4](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0-alpha.3...v0.1.0-alpha.4)

### Features

* **api:** api update ([1d38234](https://github.com/langchain-ai/langsmith-java/commit/1d382347b2bc40d0fc5c408a2d210d5a8b7b04ee))
* **api:** disabling charts and org-charts ([9513b86](https://github.com/langchain-ai/langsmith-java/commit/9513b866e94bcbc1feccbf993a7d858399b9836c))


### Bug Fixes

* **api:** disable /api/v1/repos/optimize-job ([48b96d6](https://github.com/langchain-ai/langsmith-java/commit/48b96d6df48665af0abba2480f0e91d5811c8267))
* **api:** disable optimization-jobs ([945edb4](https://github.com/langchain-ai/langsmith-java/commit/945edb47b4bc0fa82c2dbd7a629e51db43254579))
* **api:** excluding post /api/v1/prompts* ([e1a0439](https://github.com/langchain-ai/langsmith-java/commit/e1a0439908c777b281d2a6b91cbf8bfcb35afa4c))
* **api:** Rename RunRules*.transient for java target ([ea54d5a](https://github.com/langchain-ai/langsmith-java/commit/ea54d5a1a04e8b9ad6b1f80b18cb7e65a0dbc3e1))


### Chores

* disable javadocs ([0f8c477](https://github.com/langchain-ai/langsmith-java/commit/0f8c477a271c4e7771d56778f6aebcf7dc03d29e))

## 0.1.0-alpha.3 (2025-11-05)

Full Changelog: [v0.1.0...v0.1.0-alpha.3](https://github.com/langchain-ai/langsmith-java/compare/v0.1.0...v0.1.0-alpha.3)

### Features

* **api:** manual updates ([70bfdc0](https://github.com/langchain-ai/langsmith-java/commit/70bfdc0d4727e693fc60dc16b0b5c54f9ad0809a))
* **api:** manual updates ([ba17bc4](https://github.com/langchain-ai/langsmith-java/commit/ba17bc456030005106645000aaf3b6f69910587a))

## 0.1.0 (2025-11-05)

Full Changelog: [v0.0.1...v0.1.0](https://github.com/langchain-ai/langsmith-java/compare/v0.0.1...v0.1.0)

### Features

* **api:** update via SDK Studio ([d566db8](https://github.com/langchain-ai/langsmith-java/commit/d566db885648aceb59f329a8d0c9a55dffa4d56f))
* **api:** update via SDK Studio ([3b95796](https://github.com/langchain-ai/langsmith-java/commit/3b957961949fd4cafb9e300e59ad70c9323b5606))
* **api:** update via SDK Studio ([1121516](https://github.com/langchain-ai/langsmith-java/commit/1121516e4d26dc87b382b178bed2ad5a4e19c9bb))
* **api:** update via SDK Studio ([2443989](https://github.com/langchain-ai/langsmith-java/commit/2443989306c07abb715cfd56fa7233d990f65abe))
* **api:** update via SDK Studio ([154d8b6](https://github.com/langchain-ai/langsmith-java/commit/154d8b618d9a24d3244886c7a37eed727bc78056))
* **api:** update via SDK Studio ([9afbcab](https://github.com/langchain-ai/langsmith-java/commit/9afbcabf447707add64d587a7a25577570c6ea50))
* **api:** update via SDK Studio ([bad726a](https://github.com/langchain-ai/langsmith-java/commit/bad726a369361b69a24921fbee842e7c6449ff33))
* **api:** update via SDK Studio ([08ff898](https://github.com/langchain-ai/langsmith-java/commit/08ff89828ff62ed36e823cda514c96f56301f514))
* **api:** update via SDK Studio ([515bd12](https://github.com/langchain-ai/langsmith-java/commit/515bd1264635b7a6ff5fca43b4736d23a3243c00))
* **api:** update via SDK Studio ([ccaa939](https://github.com/langchain-ai/langsmith-java/commit/ccaa939ba9e47eccefbffb94a0a320c99a742e27))
* **api:** update via SDK Studio ([#10](https://github.com/langchain-ai/langsmith-java/issues/10)) ([8ce42d0](https://github.com/langchain-ai/langsmith-java/commit/8ce42d0d86b9eb2316323ecf5883060c3be6569b))
* **api:** update via SDK Studio ([#11](https://github.com/langchain-ai/langsmith-java/issues/11)) ([2a9fe2b](https://github.com/langchain-ai/langsmith-java/commit/2a9fe2b42e22ca023024900a3145c90f7f70876b))
* **api:** update via SDK Studio ([#13](https://github.com/langchain-ai/langsmith-java/issues/13)) ([db65132](https://github.com/langchain-ai/langsmith-java/commit/db651329e510afa7b4cbee0471d05f08bb7468c4))
* **api:** update via SDK Studio ([#14](https://github.com/langchain-ai/langsmith-java/issues/14)) ([79999bf](https://github.com/langchain-ai/langsmith-java/commit/79999bf54207e7c7ba190a30fee341c85f69e870))
* **api:** update via SDK Studio ([#15](https://github.com/langchain-ai/langsmith-java/issues/15)) ([134c022](https://github.com/langchain-ai/langsmith-java/commit/134c02266d7d774603ac604bb2e1138375a7679c))
* **api:** update via SDK Studio ([#16](https://github.com/langchain-ai/langsmith-java/issues/16)) ([7953ae0](https://github.com/langchain-ai/langsmith-java/commit/7953ae06de08e9362116f0c2d1a2daed89745a94))
* **api:** update via SDK Studio ([#17](https://github.com/langchain-ai/langsmith-java/issues/17)) ([8b462e1](https://github.com/langchain-ai/langsmith-java/commit/8b462e174e8bb482b7bfeecd3903b4caa0a76d97))
* **api:** update via SDK Studio ([#18](https://github.com/langchain-ai/langsmith-java/issues/18)) ([0ffa490](https://github.com/langchain-ai/langsmith-java/commit/0ffa490540523665467616d78ad0c11abcd596e3))
* **api:** update via SDK Studio ([#19](https://github.com/langchain-ai/langsmith-java/issues/19)) ([36e65ef](https://github.com/langchain-ai/langsmith-java/commit/36e65eff30b737df79f0309110cfb3fd31ad201e))
* **api:** update via SDK Studio ([#2](https://github.com/langchain-ai/langsmith-java/issues/2)) ([55c5994](https://github.com/langchain-ai/langsmith-java/commit/55c59946bba5240076888bc5dbc106b7c6e79e12))
* **api:** update via SDK Studio ([#20](https://github.com/langchain-ai/langsmith-java/issues/20)) ([6014dab](https://github.com/langchain-ai/langsmith-java/commit/6014dab0bb0cb252601045f886ab82f9ab486e8f))
* **api:** update via SDK Studio ([#21](https://github.com/langchain-ai/langsmith-java/issues/21)) ([d33b9aa](https://github.com/langchain-ai/langsmith-java/commit/d33b9aab8a15e89c204841d4bc2393a79821322b))
* **api:** update via SDK Studio ([#22](https://github.com/langchain-ai/langsmith-java/issues/22)) ([8842ad7](https://github.com/langchain-ai/langsmith-java/commit/8842ad7d4c77ba34732bc35a46b9691e4e96f27a))
* **api:** update via SDK Studio ([#23](https://github.com/langchain-ai/langsmith-java/issues/23)) ([bfc1bfe](https://github.com/langchain-ai/langsmith-java/commit/bfc1bfe92bb196d2dd144249ead8c630f5c22617))
* **api:** update via SDK Studio ([#24](https://github.com/langchain-ai/langsmith-java/issues/24)) ([c34959c](https://github.com/langchain-ai/langsmith-java/commit/c34959c24e720c97e7f217a809d8757722a29e0f))
* **api:** update via SDK Studio ([#25](https://github.com/langchain-ai/langsmith-java/issues/25)) ([18b3218](https://github.com/langchain-ai/langsmith-java/commit/18b32186ba51625597553c92acd28afa93d0daed))
* **api:** update via SDK Studio ([#26](https://github.com/langchain-ai/langsmith-java/issues/26)) ([a098ba3](https://github.com/langchain-ai/langsmith-java/commit/a098ba3e9cc1fe064c4d09d7d177814111d86668))
* **api:** update via SDK Studio ([#3](https://github.com/langchain-ai/langsmith-java/issues/3)) ([8f2c165](https://github.com/langchain-ai/langsmith-java/commit/8f2c1656243229dade53d1982b03776cd7dd1f54))
* **api:** update via SDK Studio ([#4](https://github.com/langchain-ai/langsmith-java/issues/4)) ([eb9f2ca](https://github.com/langchain-ai/langsmith-java/commit/eb9f2caa19bb047ad95d9735ce2978ed1b8de899))
* **api:** update via SDK Studio ([#5](https://github.com/langchain-ai/langsmith-java/issues/5)) ([6e2732b](https://github.com/langchain-ai/langsmith-java/commit/6e2732b4ddeefc1ef99e0b99632416e51407fa20))
* **api:** update via SDK Studio ([#6](https://github.com/langchain-ai/langsmith-java/issues/6)) ([66e3914](https://github.com/langchain-ai/langsmith-java/commit/66e39143b6a7dad335693155e059741e97f058d7))
* **api:** update via SDK Studio ([#7](https://github.com/langchain-ai/langsmith-java/issues/7)) ([42ad6b5](https://github.com/langchain-ai/langsmith-java/commit/42ad6b588e1fa6c628087a9efbe0671c715ce335))
* **api:** update via SDK Studio ([#8](https://github.com/langchain-ai/langsmith-java/issues/8)) ([1bfd5c1](https://github.com/langchain-ai/langsmith-java/commit/1bfd5c116543972511d514694a2b2b252e384739))
* **api:** update via SDK Studio ([#9](https://github.com/langchain-ai/langsmith-java/issues/9)) ([96d933d](https://github.com/langchain-ai/langsmith-java/commit/96d933d654b0b08bd091a5581b6b35dfa80fdc58))
* do not inline example ([fa22fd7](https://github.com/langchain-ai/langsmith-java/commit/fa22fd702baaaaa6c1062c73571360210a63de5c))
* fix link ([c6b8b73](https://github.com/langchain-ai/langsmith-java/commit/c6b8b737b6214b717f747002f4f5f314ebce7fbb))
* Restore custom updates ([503e992](https://github.com/langchain-ai/langsmith-java/commit/503e9927dc4d1bdabd9e0f48914d73c571719cd3))
* update builder patterns, use end options ([33019db](https://github.com/langchain-ai/langsmith-java/commit/33019db58bbbb63590dacbecd60548ea3f76ebd3))
* update README ([aa6b46d](https://github.com/langchain-ai/langsmith-java/commit/aa6b46d44f8f7b15d342d7bb4defc566fd6f5369))
* update via SDK Studio ([f66201a](https://github.com/langchain-ai/langsmith-java/commit/f66201ace3eadfb8f32d2e12eea8d83282713bbe))
* update via SDK Studio ([89fada3](https://github.com/langchain-ai/langsmith-java/commit/89fada3e45d37a8e81af6c2a5ef840bb7e67dead))
* update via SDK Studio ([df821a5](https://github.com/langchain-ai/langsmith-java/commit/df821a56cce19ffb53067585f482ccfb7ba8d437))
* update via SDK Studio ([ba80991](https://github.com/langchain-ai/langsmith-java/commit/ba809915e0ef257e4c06cdd81444cb5c93923cb5))
* update via SDK Studio ([146e79a](https://github.com/langchain-ai/langsmith-java/commit/146e79a492f1c6cd07fea0a4ef4ee9332384d8ad))
* update via SDK Studio ([0b6cc83](https://github.com/langchain-ai/langsmith-java/commit/0b6cc8326488e43db529266b8fa5183f4333e9fb))
* update via SDK Studio ([4f2d659](https://github.com/langchain-ai/langsmith-java/commit/4f2d659cf1a73ecc2539467fce4bd00930e59320))
* update via SDK Studio ([db11c5d](https://github.com/langchain-ai/langsmith-java/commit/db11c5dd9941ae2e1ff5e3620b325f5d9d18c1df))
* update via SDK Studio ([77b0683](https://github.com/langchain-ai/langsmith-java/commit/77b0683841856eddaeb433c948481809a60a1ea0))
* update via SDK Studio ([c447f29](https://github.com/langchain-ai/langsmith-java/commit/c447f2976db0d5deccce82a1fcccc91cc5072397))
* update via SDK Studio ([3e3cf2a](https://github.com/langchain-ai/langsmith-java/commit/3e3cf2aa5a0b014951c1c3c27da59f5e3414aa11))
* update via SDK Studio ([9ae290c](https://github.com/langchain-ai/langsmith-java/commit/9ae290cfef922c77d75a60aecd7270dee313aeea))
* update via SDK Studio ([ea990f2](https://github.com/langchain-ai/langsmith-java/commit/ea990f2c94faedb8241161907f6736b7eb96f553))
* update via SDK Studio ([5809aaf](https://github.com/langchain-ai/langsmith-java/commit/5809aaf7b39fd3fe6ccecb5ad21c38f89c2eed96))
* updates ([eb0044a](https://github.com/langchain-ai/langsmith-java/commit/eb0044a2a4b0d7f90e9842eb7fa53503d7c85232))
* Use new sonatype publishing plugin ([d3f8fb2](https://github.com/langchain-ai/langsmith-java/commit/d3f8fb2c0931c78f9a830b3fd4d0a398e5c481f1))


### Bug Fixes

* remove outdated directories ([e2ac9ba](https://github.com/langchain-ai/langsmith-java/commit/e2ac9ba0531d06420d3517e28aca84975446b222))
* rename example directory directory ([6225cca](https://github.com/langchain-ai/langsmith-java/commit/6225ccac5a6fac48c2fc4bb637a76b01579e4a6b))


### Chores

* **docs:** update readme headline ([7cc251a](https://github.com/langchain-ai/langsmith-java/commit/7cc251affecbc6c316d6526ccfc95bb6288a2c8e))
* go live ([#1](https://github.com/langchain-ai/langsmith-java/issues/1)) ([2c86176](https://github.com/langchain-ai/langsmith-java/commit/2c86176ee0910ea2deabf3f55ef1f5e2dd46b522))
* rm -rf all to reset publishing from stainless ([aa5e0f7](https://github.com/langchain-ai/langsmith-java/commit/aa5e0f7de3196ef63fd3a942b5d8dcfafb432d53))
* sync repo ([9e876f6](https://github.com/langchain-ai/langsmith-java/commit/9e876f623d7e925554baac296b27b0db7eb29d29))
* update SDK settings ([61bfe11](https://github.com/langchain-ai/langsmith-java/commit/61bfe11f7c82eb3bc848e218cb81b435f0455935))
* use langsmith-java as Maven artifact id ([22881d9](https://github.com/langchain-ai/langsmith-java/commit/22881d97b2e4944818e02d62c0a35f0874ab4131))
