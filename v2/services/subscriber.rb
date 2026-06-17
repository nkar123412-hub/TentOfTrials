require 'redis'
require 'json'

redis = Redis.new(url: ENV.fetch('REDIS_URL', 'redis://localhost:6379'))
channel = 'v2:market:BTC/USD'

puts "Listening to channel: #{channel}..."
redis.subscribe(channel) do |on|
  on.message do |channel, msg|
    data = JSON.parse(msg)
    puts "[#{Time.now}] Received tick for #{data[:instrument]}: #{data[:price]}"
  end
end
