const { merge } = require('webpack-merge');
const common = require('./webpack.common.js');
const path = require('path');
const HtmlWebpackPlugin = require('html-webpack-plugin');

const SOURCE_ROOT = __dirname + '/src/main/webpack';

module.exports = env => {

    const writeToDisk = env && Boolean(env.writeToDisk);

    return merge(common, {
        mode: 'development',
        performance: {
            hints: 'warning',
            maxAssetSize: 1048576,
            maxEntrypointSize: 1048576
        },
        plugins: [
            new HtmlWebpackPlugin({
                template: path.resolve(__dirname, SOURCE_ROOT + '/static/index.html')
            }),
            {
                apply(compiler) {
                    compiler.hooks.afterCompile.tap('WatchHTLFiles', (compilation) => {
                        const componentsDir = path.resolve(__dirname, '../ui.apps/src/main/content/jcr_root/apps/citi-bank/components');
                        compilation.contextDependencies.add(componentsDir);
                    });
                }
            }
        ],
        watchOptions: {
            poll: 1000,
            ignored: [
                '**/node_modules/**',
                '**/clientlibs/**'
            ],
        },
        devServer: {
            proxy: [{
                context: ['/content', '/etc.clientlibs'],
                target: 'http://localhost:4502',
            }],
            client: {
                overlay: {
                    errors: true,
                    warnings: false,
                },
            },
            watchFiles: ['src/**/*',
                path.resolve(__dirname, '../ui.apps/src/main/content/jcr_root/apps/**/*.html')],
            hot: false,
            devMiddleware: {
                writeToDisk: writeToDisk
            }
        }
    });
}
